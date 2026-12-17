package ro.my.note.mynote.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ro.my.note.mynote.dto.request.NoteRequest;
import ro.my.note.mynote.dto.response.NoteResponse;
import ro.my.note.mynote.service.NotesService;

@Slf4j
@RestController
// Genereaza constructor pentru dependentele final, pe care Spring le injecteaza.
@RequiredArgsConstructor
@RequestMapping("/api")
public class NoteController {

    private final NotesService notesService;

    @PostMapping("/notes")
    public ResponseEntity<NoteResponse> createNote(@RequestBody @Valid NoteRequest noteRequest) {
        NoteResponse noteResponse = notesService.createNote(noteRequest);

        return ResponseEntity.status(HttpStatus.CREATED).body(noteResponse);
    }
}
