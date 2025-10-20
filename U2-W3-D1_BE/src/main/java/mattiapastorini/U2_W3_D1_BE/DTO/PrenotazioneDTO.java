package mattiapastorini.U2_W3_D1_BE.DTO;


import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record PrenotazioneDTO(
        @NotNull(message = "L'ID del dipendente è obbligatorio")
        Long dipendenteId,

        @NotNull(message = "L'ID del viaggio è obbligatorio")
        Long viaggioId,

        @NotNull(message = "La data di richiesta è obbligatoria")
        LocalDate dataRichiesta,

        @Size(max = 500, message = "La nota non può superare i 500 caratteri")
        String nota
) {
}
