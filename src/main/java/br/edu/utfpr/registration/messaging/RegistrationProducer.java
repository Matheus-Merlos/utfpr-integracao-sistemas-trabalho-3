package br.edu.utfpr.registration.messaging;

import br.edu.utfpr.registration.api.RegistrationRequestDto;
import br.edu.utfpr.registration.api.RegistrationResponseDto;
import br.edu.utfpr.registration.exception.MessagingException;
import org.springframework.amqp.AmqpException;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class RegistrationProducer {

    private final RabbitTemplate rabbitTemplate;
    private final String requestRoutingKey;
    private final String resultRoutingKey;

    public RegistrationProducer(RabbitTemplate rabbitTemplate, @Value("${spring.rabbitmq.ra}") String ra
    ) {
        this.rabbitTemplate = rabbitTemplate;
        this.requestRoutingKey = ra + ".solicitadas";
        this.resultRoutingKey = ra + ".resultado";
    }

    public void publishRegistrationRequest(RegistrationRequestDto requestDto) {
        try {
            rabbitTemplate.convertAndSend(RabbitMqConfig.EXCHANGE_NAME, this.requestRoutingKey, requestDto);
        } catch (AmqpException e) {
            throw new MessagingException("Erro ao enviar solicitação de matrícula", e);
        }
    }

    public void sendRegistrationResult(RegistrationResponseDto responseDto) {
        try {
            rabbitTemplate.convertAndSend(RabbitMqConfig.EXCHANGE_NAME, this.resultRoutingKey, responseDto);
        } catch (AmqpException e) {
            throw new MessagingException("Erro ao enviar resultado de matrícula", e);
        }
    }
}
