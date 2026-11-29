package br.edu.utfpr.registration.exception;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // responsavel por deixar a mensagem do beanvalidator mais biontinha
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ValidationError> handleBeanValidationError(MethodArgumentNotValidException ex,
                                                                 HttpServletRequest request) {

        List<ErrorField> errors = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map((error) -> new ErrorField(error.getField(), error.getDefaultMessage()))
                .toList();

        ValidationError error = new ValidationError(HttpStatus.BAD_REQUEST.value(),
                "Dados errados. Verifique os campos informados.", request.getRequestURI(), errors);

        return ResponseEntity.badRequest().body(error);
    }
}
