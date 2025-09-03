package co.com.crediya.api;

import co.com.crediya.api.dtos.SolicitudeRequest;
import co.com.crediya.api.mapper.SolicitudeMapperAPI;
import co.com.crediya.usecase.solicitude.SolicitudeUseCase;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

@Slf4j
@Component
@RequiredArgsConstructor
public class Handler {
    private  final SolicitudeUseCase solicitudeUseCase;
//private  final UseCase2 useCase2;

    public Mono<ServerResponse> SolicitudeRegister(ServerRequest request) {
        log.info("Starting Solicitude Registration");
        return request.bodyToMono(SolicitudeRequest.class)
                .map(SolicitudeMapperAPI::toModel)
                .flatMap(solicitudeUseCase::solicitudeRegister)
                .doOnSuccess(solicitude -> log.info("Solicitude registered with id: {}", solicitude.getIdSolicitude()))
                .map(SolicitudeMapperAPI::toResponse)
                .flatMap(solicitudeResponse -> ServerResponse
                        .status(HttpStatus.CREATED)
                        .contentType(MediaType.APPLICATION_JSON)
                        .bodyValue(solicitudeResponse))
                .onErrorResume(IllegalArgumentException.class, e -> {
                    if ("Solicitude doesn't exist".equals(e.getMessage())) {
                        return ServerResponse.status(HttpStatus.CONFLICT) // 409
                                .contentType(MediaType.APPLICATION_JSON)
                                .bodyValue("{\"error\":\"" + e.getMessage() + "\"}");
                    }
                    return ServerResponse.badRequest() // 400
                            .contentType(MediaType.APPLICATION_JSON)
                            .bodyValue("{\"error\":\"" + e.getMessage() + "\"}");
                });
    }
}
