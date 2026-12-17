package ro.my.note.mynote.mapper;

import org.springframework.stereotype.Component;
import ro.my.note.mynote.dto.request.NoteRequest;
import ro.my.note.mynote.dto.response.NoteResponse;
import ro.my.note.mynote.entity.Note;

@Component
public class NoteMapper {

    public Note mapNoteRequestToNote(NoteRequest noteRequest) {
        Note note = new Note();
        note.setTitle(noteRequest.getTitle());
        note.setContent(noteRequest.getContent());
        return note;
    }

    public NoteResponse mapNoteToNoteResponse(Note note) {
        return new NoteResponse(
                note.getId(),
                note.getTitle(),
                note.getContent(),
                note.getCreatedAt(),
                note.getUpdatedAt()
        );
    }
}
