package ro.my.note.mynote.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
// Constructor cu toate campurile: util pentru crearea manuala a DTO-ului.
@AllArgsConstructor
// Constructor gol: folosit de obicei de Jackson pentru a crea DTO-ul din JSON.
@NoArgsConstructor
public class NoteRequest {
    @NotBlank
    @Size(max = 100)
    String title;

    @NotNull
    String content;

}
