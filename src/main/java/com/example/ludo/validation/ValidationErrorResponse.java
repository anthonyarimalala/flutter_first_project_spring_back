package com.example.ludo.validation;

import java.util.List;

public class ValidationErrorResponse {
    private List<FieldErrorDetails> errors;

    // Constructeur, getters et setters

    public ValidationErrorResponse(List<FieldErrorDetails> errors) {
        this.errors = errors;
    }

    public List<FieldErrorDetails> getErrors() {
        return errors;
    }

    public void setErrors(List<FieldErrorDetails> errors) {
        this.errors = errors;
    }
}
