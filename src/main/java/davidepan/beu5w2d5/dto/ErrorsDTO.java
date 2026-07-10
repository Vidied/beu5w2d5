package davidepan.beu5w2d5.dto;

import java.time.LocalDateTime;

public record ErrorsDTO(
    String message,
    LocalDateTime timestamp
) {
}
