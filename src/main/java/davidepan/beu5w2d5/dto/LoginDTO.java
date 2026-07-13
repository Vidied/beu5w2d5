package davidepan.beu5w2d5.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;

public record LoginDTO(
        @NotEmpty(message = "L'email è obbligatoria")
        @Email(message = "L'email non è valida")
        String email,
        @NotEmpty(message = "La password è obbligatoria")
        String password
) {}