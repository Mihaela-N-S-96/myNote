package ro.my.note.mynote.dto.response;

import lombok.Builder;

import java.time.Instant;
import java.util.UUID;

@Builder
public record NoteResponse(
        UUID id,
        String title,
        String content,
        Instant createdAt,
        Instant updatedAt
) {
}
