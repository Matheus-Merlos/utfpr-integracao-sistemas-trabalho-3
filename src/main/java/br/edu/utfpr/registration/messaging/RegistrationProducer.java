package br.edu.utfpr.registration.messaging;

import br.edu.utfpr.registration.api.RegistrationRequestDto;
import br.edu.utfpr.registration.api.RegistrationResponseDto;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class RegistrationProducer {

    private final RabbitTemplate rabbitTemplate;
    private final String requestRoutingKey;
    private final String resultRoutingKey;

    public RegistrationProducer(RabbitTemplate rabbitTemplate, @Value("${app.rabbitmq.ra}") String ra
    ) {
        this.rabbitTemplate = rabbitTemplate;
        this.requestRoutingKey = ra + ".solicitadas";
        this.resultRoutingKey = ra + ".resultado";
    }

    public void publishRegistrationRequest(RegistrationRequestDto requestDto) {
        rabbitTemplate.convertAndSend(RabbitMqConfig.EXCHANGE_NAME, this.requestRoutingKey, requestDto);
    }

    public void sendRegistrationResult(RegistrationResponseDto responseDto) {
        rabbitTemplate.convertAndSend(RabbitMqConfig.EXCHANGE_NAME, resultRoutingKey, responseDto);
    }
}
