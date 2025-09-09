package co.com.crediya.r2dbc;

import co.com.crediya.model.solicitude.Solicitude;
import co.com.crediya.model.type.Type;
import co.com.crediya.r2dbc.entity.SolicitudeEntity;
import co.com.crediya.r2dbc.entity.TypeEntity;
import org.springframework.data.repository.query.ReactiveQueryByExampleExecutor;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Mono;

public interface TypeReactiveRepository extends ReactiveCrudRepository<TypeEntity, String>, ReactiveQueryByExampleExecutor<TypeEntity> {
    Mono<Boolean> existsByIdType(String idType);
}
