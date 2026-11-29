package br.edu.utfpr.registration.api;

public record RegistrationResponseDto (
    String ra,
    String name,
    String course,
    String status
) {
}
