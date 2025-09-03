package br.edu.catolica.ppi.ms_product.exception;

import br.edu.catolica.ppi.ms_product.dto.ErrorResponseDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

import java.time.LocalDateTime;
import java.util.HashMap;
import org.springframework.validation.FieldError;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ProductAlreadyExistsException.class)
    public ResponseEntity<ErrorResponseDTO> handleProductExists(ProductAlreadyExistsException ex, WebRequest req) {
        var dto = ErrorResponseDTO.builder()
                .apiPath(req.getDescription(false))
                .errorMessage(ex.getMessage())
                .errorStatusCode(HttpStatus.BAD_REQUEST.value())
                .localDateTime(LocalDateTime.now())
                .build();
        return new ResponseEntity<>(dto, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<ErrorResponseDTO> handleNotFound(NotFoundException ex, WebRequest req) {
        var dto = ErrorResponseDTO.builder()
                .apiPath(req.getDescription(false))
                .errorMessage(ex.getMessage())
                .errorStatusCode(HttpStatus.NOT_FOUND.value())
                .localDateTime(LocalDateTime.now())
                .build();
        return new ResponseEntity<>(dto, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponseDTO> handleGeneric(Exception ex, WebRequest req) {
        var dto = ErrorResponseDTO.builder()
                .apiPath(req.getDescription(false))
                .errorMessage(ex.getMessage())
                .errorStatusCode(HttpStatus.INTERNAL_SERVER_ERROR.value())
                .localDateTime(LocalDateTime.now())
                .build();
        return new ResponseEntity<>(dto, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @org.springframework.web.bind.annotation.ExceptionHandler(MethodArgumentNotValidException.class)
    protected ResponseEntity<Object> handleMethodArgumentNotValid(MethodArgumentNotValidException ex) {
        var validationErrors = new HashMap<String, String>();
        ex.getBindingResult().getAllErrors().forEach(error -> {
            var field = ((FieldError) error).getField();
            var msg = error.getDefaultMessage();
            validationErrors.put(field, msg);
        });
        return new ResponseEntity<>(validationErrors, HttpStatus.BAD_REQUEST);
    }
}

