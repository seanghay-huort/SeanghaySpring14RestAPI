package co.istad.restapi.exception.handler;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.HandlerMethodValidationException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ProblemDetail handle(MethodArgumentNotValidException e) {
        log.error("Payload Validation error occurred", e);
        ProblemDetail pd = e.getBody();

        List<Map<String, Object>> errors = new ArrayList<>();
        e.getFieldErrors().forEach(fieldError -> {
           Map<String, Object> eachError = new HashMap<>();
           eachError.put("field", fieldError.getField());
           eachError.put("reason", fieldError.getDefaultMessage());
           errors.add(eachError);
        });
        pd.setProperty("errors", errors);
        return pd;
    }

    @ExceptionHandler(HandlerMethodValidationException.class)
    public ProblemDetail handle(HandlerMethodValidationException e) {
        log.error("HandlerMethodValidationException occurred", e);
        ProblemDetail pd = ProblemDetail.forStatusAndDetail(e.getStatusCode(), e.getReason());
        pd.setTitle("Business Logic Error");
        return pd;
    }
}
