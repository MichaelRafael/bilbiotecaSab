package br.com.fuctura.biblioteca.sabado.exception;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class ValidationError extends StandardError {

    List<FieldError> errors = new ArrayList<>();

    public ValidationError(LocalDateTime timestamp, Integer status, String message, String path) {
        super(timestamp, status, message, path);
    }

    public List<FieldError> getErrors() {
        return errors;
    }

    public void addErrors(String defaultMessage, String field) {
        this.errors.add(new FieldError(defaultMessage, field));
    }

}
