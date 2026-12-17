package ro.my.note.mynote.controller;


import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Bean;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import ro.my.note.mynote.dto.request.NoteRequest;
import ro.my.note.mynote.dto.response.NoteResponse;
import ro.my.note.mynote.service.NotesService;

import java.time.Instant;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(NoteController.class)
public class NoteControllerTest {

    @MockitoBean
    private NotesService noteService;
    @Autowired
    private MockMvc mockMvc;

    @Test
    public void createNoteTest_whenValidRequest_thenReturnCreateResponse() throws Exception {
        //given
        NoteResponse expected = new NoteResponse(
                UUID.randomUUID(),
                "Test Note",
                "This is a test note content.",
                Instant.now(),
                Instant.now()
        );
        when(noteService.createNote(any(NoteRequest.class))).thenReturn(expected);

        //when-then
        mockMvc.perform(post("/api/notes")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                {
                  "title": "Test Note",
                  "content": "This is a test note content."
                }
                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.title").value("Test Note"));


    }
}
