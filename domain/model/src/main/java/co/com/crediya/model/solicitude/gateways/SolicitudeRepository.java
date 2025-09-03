package co.com.crediya.model.solicitude.gateways;

import co.com.crediya.model.solicitude.Solicitude;
import reactor.core.publisher.Mono;

public interface SolicitudeRepository {
    Mono<Solicitude> saveSolicitude(Solicitude solicitude);
    Mono<Solicitude> findByEmail(String email);
}
