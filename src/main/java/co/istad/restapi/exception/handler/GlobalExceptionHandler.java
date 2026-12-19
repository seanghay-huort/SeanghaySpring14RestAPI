package co.istad.restapi.exception.handler;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ProblemDetail handle(MethodArgumentNotValidException e) {
        log.error("Payload Validation error occurred", e);
        ProblemDetail pd = e.getBody();
        pd.setTitle("Payload Request is invalid");
        return pd;
    }

    @ExceptionHandler(ResponseStatusException.class)
    public ProblemDetail handle(ResponseStatusException e) {
        log.error("ResponseStatusException occurred", e);
        ProblemDetail pd = ProblemDetail.forStatusAndDetail(e.getStatusCode(), e.getReason());
        pd.setTitle("Business Logic Error");
        return pd;
    }
}
