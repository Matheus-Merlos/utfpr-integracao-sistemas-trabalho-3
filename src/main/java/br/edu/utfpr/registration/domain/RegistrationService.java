package br.edu.utfpr.registration.domain;

import br.edu.utfpr.registration.api.RegistrationRequestDto;
import br.edu.utfpr.registration.api.RegistrationResponseDto;
import br.edu.utfpr.registration.data.RegistrationEntity;
import br.edu.utfpr.registration.data.RegistrationRepository;
import br.edu.utfpr.registration.messaging.RegistrationProducer;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class RegistrationService {

    private final RegistrationProducer registrationProducer;
    private final RegistrationRepository registrationRepository;

    public void publish(RegistrationRequestDto requestDto) {
        this.registrationProducer.publishRegistrationRequest(requestDto);
    }

    public RegistrationResponseDto processRegistration(RegistrationRequestDto requestDto) {
        RegistrationStatus status = RegistrationStatus.FALHA;

        if (isValid(requestDto)) {
            try {
                RegistrationEntity entity = new RegistrationEntity(
                        requestDto.ra(),
                        requestDto.nome(),
                        requestDto.curso()
                );
                this.registrationRepository.save(entity);
                status = RegistrationStatus.SUCESSO;
            } catch (DataAccessException e) {
                log.error("Erro ao persistir matrícula do RA {}: {}", requestDto.ra(), e.getMessage(), e);
            }
        }

        RegistrationResponseDto responseDto = new RegistrationResponseDto(
                requestDto != null ? requestDto.ra() : null,
                requestDto != null ? requestDto.nome() : null,
                requestDto != null ? requestDto.curso() : null,
                status.name()
        );

        this.registrationProducer.sendRegistrationResult(responseDto);
        return responseDto;
    }

    private boolean isValid(RegistrationRequestDto requestDto) {
        return requestDto != null
                && isFilled(requestDto.ra())
                && isFilled(requestDto.nome())
                && isFilled(requestDto.curso());
    }

    private boolean isFilled(String value) {
        return value != null && !value.isBlank();
    }
}
