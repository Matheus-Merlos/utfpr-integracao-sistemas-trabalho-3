package br.edu.utfpr.registration.api;

import jakarta.validation.constraints.NotBlank;

public record RegistrationRequestDto (

    @NotBlank(message = "RA do Aluno Obrigatório.")
    String ra,

    @NotBlank(message = "Nome do Aluno Obrigatório.")
    String nome,

    @NotBlank(message = "Curso da Matrícula Obrigatório.")
    String curso
) {
}
