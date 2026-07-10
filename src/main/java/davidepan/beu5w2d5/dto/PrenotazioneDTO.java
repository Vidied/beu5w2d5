package davidepan.beu5w2d5.dto;

import davidepan.beu5w2d5.enums.PreferenzeDefault;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record PrenotazioneDTO(
    @NotNull(message = "L'ID del dipendente è obbligatorio!")
    Long dipendenteId,

    @NotNull(message = "L'ID del viaggio è obbligatorio!")
    Long viaggioId,

    String note,

    PreferenzeDefault preferenzeDefault
) {}