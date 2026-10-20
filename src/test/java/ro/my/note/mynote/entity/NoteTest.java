package ro.my.note.mynote.entity;

import jakarta.validation.Validation;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class NoteTest {

    @Test
    void acceptsNoteWithTitleAndEmptyContent() {
        try (ValidatorFactory factory = Validation.buildDefaultValidatorFactory()) {
            Note note = new Note("Shopping list", "");

            assertThat(factory.getValidator().validate(note)).isEmpty();
        }
    }

    @Test
    void rejectsBlankOrOverlongTitleAndNullContent() {
        try (ValidatorFactory factory = Validation.buildDefaultValidatorFactory()) {
            Note blankTitle = new Note("  ", "Content");
            Note overlongTitle = new Note("a".repeat(201), "Content");
            Note nullContent = new Note("Title", null);

            assertThat(factory.getValidator().validate(blankTitle))
                    .extracting(violation -> violation.getPropertyPath().toString())
                    .containsExactly("title");
            assertThat(factory.getValidator().validate(overlongTitle))
                    .extracting(violation -> violation.getPropertyPath().toString())
                    .containsExactly("title");
            assertThat(factory.getValidator().validate(nullContent))
                    .extracting(violation -> violation.getPropertyPath().toString())
                    .containsExactly("content");
        }
    }
}
