package co.com.crediya.r2dbc;

import co.com.crediya.model.solicitude.Solicitude;
import co.com.crediya.r2dbc.entity.SolicitudeEntity;
import org.springframework.data.repository.query.ReactiveQueryByExampleExecutor;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Mono;

// TODO: This file is just an example, you should delete or modify it
public interface MyReactiveRepository extends ReactiveCrudRepository<SolicitudeEntity, String>, ReactiveQueryByExampleExecutor<SolicitudeEntity> {
    Mono<Solicitude> findByEmail(String email);
}
