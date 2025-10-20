package mattiapastorini.U2_W3_D1_BE.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import mattiapastorini.Gestione_viaggi_aziendali.Enum.StatoViaggio;

import java.time.LocalDate;

public record ViaggioDTO(
        @NotBlank(message = "La destinazione è obbligatoria")
        @Size(min = 3, max = 30, message = "La destinazione deve avere una lunghezza che va tra i 3 e i 30 caratteri")
        String destinazione,
        @NotNull(message = "La data del viaggio è obbligatoria")
        LocalDate dataViaggio,
        @NotNull(message = "Lo stato del viaggio è obbligatorio")
        StatoViaggio statoViaggio
) {
}
