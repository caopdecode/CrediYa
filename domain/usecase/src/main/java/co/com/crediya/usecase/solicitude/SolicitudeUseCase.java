package co.com.crediya.usecase.solicitude;

import co.com.crediya.model.solicitude.Solicitude;
import co.com.crediya.model.solicitude.gateways.SolicitudeRepository;
import co.com.crediya.model.type.gateways.TypeRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

import java.util.Objects;
import java.util.UUID;

@RequiredArgsConstructor
public class SolicitudeUseCase {
    private final SolicitudeRepository solicitudeRepository;
    private final TypeRepository typeRepository;

    public Mono<Solicitude> solicitudeRegister(Solicitude solicitude){
        /*if (Objects.isNull(solicitude.getIdSolicitude()) || solicitude.getIdSolicitude().isBlank()) {
            solicitude.setIdSolicitude(UUID.randomUUID().toString());
        }*/

        if(Objects.isNull(solicitude.getAmount()) || solicitude.getAmount().toString().isBlank()){
            return Mono.error(new IllegalArgumentException("Solicitude amount is required"));
        }

        if(Objects.isNull(solicitude.getTerm()) || solicitude.getTerm().isBlank()){
            return Mono.error(new IllegalArgumentException("Solicitude term is required"));
        }

        if(Objects.isNull(solicitude.getEmail()) || solicitude.getEmail().isBlank()){
            return Mono.error(new IllegalArgumentException("Solicitude client email is required"));
        }

        if (Objects.isNull(solicitude.getIdStateFk()) || solicitude.getIdStateFk().isBlank()) {
            solicitude.setIdStateFk("1");
        }

        if (Objects.isNull(solicitude.getIdTypeFk()) || solicitude.getIdTypeFk().isBlank()) {
            return Mono.error(new IllegalArgumentException("Solicitude type is required"));
        }

        return typeRepository.existsById(solicitude.getIdTypeFk())
                .filter(Boolean::booleanValue)
                .switchIfEmpty(Mono.error(new IllegalArgumentException("Type doesn't exist")))
                .flatMap(exists -> solicitudeRepository.saveSolicitude(solicitude));
    }
}
