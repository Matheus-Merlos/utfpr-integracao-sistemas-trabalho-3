package br.edu.utfpr.registration.messaging;

import br.edu.utfpr.registration.api.RegistrationResponseDto;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class RegistrationResultConsumer {

    @RabbitListener(queues = "aluno.${spring.rabbitmq.ra}.matriculas.resultado")
    public void consumeRegistrationResult(RegistrationResponseDto responseDto) {
        if (responseDto == null) {
            log.warn("Resultado de matrícula nulo recebido.");
            return;
        }

        String nome = formatField(responseDto.nome());
        String ra = formatField(responseDto.ra());

        log.info("Matrícula do aluno {} (RA: {}) processada com status {}.",
                nome,
                ra,
                responseDto.status());
    }

    private String formatField(String value) {
        return (value != null && !value.isBlank()) ? value : "não informado";
    }
}
