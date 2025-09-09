package co.com.crediya.model.type.gateways;

import co.com.crediya.model.type.Type;
import reactor.core.publisher.Mono;

public interface TypeRepository {
    Mono<Boolean> existsById(String id);
}
