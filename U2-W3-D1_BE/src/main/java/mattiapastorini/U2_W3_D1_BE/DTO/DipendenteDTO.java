package mattiapastorini.U2_W3_D1_BE.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record DipendenteDTO(
        @NotBlank(message = "Lo username è obbligatorio")
        @Size(min = 3, max = 30, message = "Lo username deve avere una lunghezza tra i 3 e i 30 caratteri")
        String username,
        @NotBlank(message = "Il nome è obbligatorio")
        @Size(min = 3, max = 30, message = "Lo nome deve avere una lunghezza tra i 3 e i 30 caratteri")
        String nome,
        @NotBlank(message = "Il cognome è obbligatorio")
        @Size(min = 3, max = 30, message = "Lo cognome deve avere una lunghezza tra i 3 e i 30 caratteri")
        String cognome,
        @NotBlank(message = "l'email è obbligatoria")
        @Email(message = "Il formato della mail inserito non è valido")
        String email

        ) {
}
