package ro.my.note.mynote.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import ro.my.note.mynote.dto.request.NoteRequest;
import ro.my.note.mynote.dto.response.NoteResponse;
import ro.my.note.mynote.entity.Note;
import ro.my.note.mynote.mapper.NoteMapper;
import ro.my.note.mynote.repository.NotesRepository;

@Slf4j
@Service
@RequiredArgsConstructor
public class NotesService {

    private final NotesRepository notesRepository;
    private final NoteMapper noteMapper;

    public NoteResponse createNote(NoteRequest noteRequest) {
        Note note = noteMapper.mapNoteRequestToNote(noteRequest);
        Note savedNote = notesRepository.save(note);

        return noteMapper.mapNoteToNoteResponse(savedNote);
    }
}
