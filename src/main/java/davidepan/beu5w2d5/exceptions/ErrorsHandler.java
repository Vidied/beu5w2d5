package davidepan.beu5w2d5.exceptions;

import davidepan.beu5w2d5.dto.ErrorsDTO;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class ErrorsHandler {

  @ExceptionHandler(ResourceNotFoundException.class)
  @ResponseStatus(HttpStatus.NOT_FOUND)
  public ErrorsDTO handleNotFound(ResourceNotFoundException e) {
    return new ErrorsDTO(e.getMessage(), LocalDateTime.now());
  }

  @ExceptionHandler(BadRequestException.class)
  @ResponseStatus(HttpStatus.BAD_REQUEST)
  public ErrorsDTO handleBadRequest(BadRequestException e) {
    return new ErrorsDTO(e.getMessage(), LocalDateTime.now());
  }

  @ExceptionHandler(Exception.class)
  @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
  public ErrorsDTO handleGenericError(Exception e) {
    e.printStackTrace();
    return new ErrorsDTO("Errore del server!", LocalDateTime.now());
  }

  @ExceptionHandler(UnauthorizedException.class)
  @ResponseStatus(HttpStatus.UNAUTHORIZED)
  public ErrorsDTO handleUnauthorized(UnauthorizedException ex) {
    return new ErrorsDTO(ex.getMessage(), LocalDateTime.now());
  }
}