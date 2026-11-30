package br.edu.utfpr.registration.messaging;

import br.edu.utfpr.registration.api.RegistrationRequestDto;
import br.edu.utfpr.registration.domain.RegistrationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class RegistrationRequestConsumer {

    private final RegistrationService registrationService;

    @RabbitListener(queues = "aluno.${spring.rabbitmq.ra}.matriculas.solicitadas")
    public void consumeRegistrationRequest(RegistrationRequestDto requestDto) {
        log.info("Solicitação de matrícula recebida: {}", requestDto);
        this.registrationService.processRegistration(requestDto);
    }
}
