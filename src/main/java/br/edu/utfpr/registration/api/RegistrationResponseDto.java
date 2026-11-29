package br.edu.utfpr.registration.api;

public record RegistrationResponseDto (
    String ra,
    String nome,
    String curso,
    String status
) {
}
