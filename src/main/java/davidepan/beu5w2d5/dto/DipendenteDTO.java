package davidepan.beu5w2d5.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record DipendenteDTO(
    @NotBlank(message = "Username obbligatorio!")
    @Size(min = 3, max = 30, message = "Lo username deve comprendere da 3 a 30 caratteri!")
    String username,

    @NotBlank(message = "Nome obbligatorio!")
    @Size(min = 2, max = 30, message = "Il nome deve comprendere da 2 a 30 caratteri!")
    String nome,

    @NotBlank(message = "Cognome obbligatorio!")
    @Size(min = 2, max = 30, message = "Il cognome deve comprendere da 2 a 30 caratteri!")
    String cognome,

    @NotBlank(message = "Email obbligatoria!")
    @Email(message = "Inserisci una email valida!")
    String email,

    @NotBlank(message = "La password è obbligatoria!")
    @Size(min = 4, message = "La password deve avere almeno 4 caratteri")
    String password
) {}



  

