package ro.my.note.mynote.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ro.my.note.mynote.entity.Note;

import java.util.UUID;

@Repository
public interface NotesRepository extends JpaRepository<Note, UUID> {

}
