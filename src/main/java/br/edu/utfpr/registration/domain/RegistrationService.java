package br.edu.utfpr.registration.domain;

import br.edu.utfpr.registration.api.RegistrationRequestDto;
import br.edu.utfpr.registration.messaging.RegistrationProducer;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RegistrationService {

    private final RegistrationProducer registrationProducer;


    public void publish(RegistrationRequestDto requestDto) {
        this.registrationProducer.publishRegistrationRequest(requestDto);
    }
}
