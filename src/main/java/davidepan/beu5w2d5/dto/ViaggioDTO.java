package davidepan.beu5w2d5.dto;

import davidepan.beu5w2d5.enums.StatoViaggio;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record ViaggioDTO(
    @NotBlank(message = "Destinazione obbligatoria")
    @Size(min = 3, max = 30, message = "La destinazione deve comprendere da 3 a 30 caratteri!")
    String destinazione,

    @NotNull(message = "Data obbligatoria!")
    LocalDate data,

    @NotNull(message = "Lo stato del viaggio è obbliagatorio!")
    StatoViaggio statoViaggio

) {
}
