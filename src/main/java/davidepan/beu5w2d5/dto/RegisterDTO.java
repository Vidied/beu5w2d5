package davidepan.beu5w2d5.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

public record RegisterDTO(
        @NotEmpty(message = "L'username è obbligatorio")
        String username,
        @NotEmpty(message = "Il nome è obbligatorio")
        String nome,
        @NotEmpty(message = "Il cognome è obbligatorio")
        String cognome,
        @NotEmpty(message = "L'email è obbligatoria")
        @Email(message = "L'email non è valida")
        String email,
        @NotEmpty(message = "La password è obbligatoria")
        @Size(min = 4, message = "La password deve avere almeno 4 caratteri")
        String password
) {}