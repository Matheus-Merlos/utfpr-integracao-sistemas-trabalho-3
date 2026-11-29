package br.edu.utfpr.registration.exception;

import lombok.AllArgsConstructor;
import lombok.Data;

// classe que representa um campo de erro do bean validation
// resolvi criar para deixar mais bonitinho as mensagens dele
@AllArgsConstructor
@Data
public class ErrorField {

    String field;

    String message;
}