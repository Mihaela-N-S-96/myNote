package ro.my.note.mynote.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import ro.my.note.mynote.dto.request.NoteRequest;
import ro.my.note.mynote.dto.response.NoteResponse;
import ro.my.note.mynote.entity.Note;
import ro.my.note.mynote.mapper.NoteMapper;
import ro.my.note.mynote.repository.NotesRepository;

import java.util.UUID;

import static java.util.UUID.randomUUID;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class NotesServiceTest {

    @Mock
    private NoteMapper noteMapper;

    @Mock
    private NotesRepository notesRepository;

    @InjectMocks
    private NotesService notesService;

    @Test
    public void createNoteTest_whenNoteRequestIsValid_shouldReturnNoteResponse() {
        //given
        String id = randomUUID().toString();
        NoteRequest noteRequest = new NoteRequest();
        noteRequest.setTitle("Test Note");
        noteRequest.setContent("This is a test note.");

        Note note = new Note();
        note.setId(UUID.fromString(id));
        note.setTitle("Test Note");
        note.setContent("This is a test note.");

        NoteResponse noteResponse = new NoteResponse(
                UUID.fromString(id),
                "Test Note",
                "This is a test note.",
                null,
                null
        );

        when(noteMapper.mapNoteRequestToNote(noteRequest)).thenReturn(note);
        when(notesRepository.save(note)).thenReturn(note);
        when(noteMapper.mapNoteToNoteResponse(note)).thenReturn(noteResponse);

        //when
        var response = notesService.createNote(noteRequest);

        //then
        assertEquals(noteResponse, response);
    }
}
