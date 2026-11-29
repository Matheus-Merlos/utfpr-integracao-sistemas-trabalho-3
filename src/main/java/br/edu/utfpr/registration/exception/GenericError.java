package br.edu.utfpr.registration.exception;

import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class GenericError {
    String title;

    Integer status;

    String message;
}