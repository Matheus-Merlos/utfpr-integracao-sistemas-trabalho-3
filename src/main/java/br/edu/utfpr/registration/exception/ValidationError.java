package br.edu.utfpr.registration.exception;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class ValidationError {

    Integer status;

    String message;

    String uri;

    List<ErrorField> erros;
}
