package co.com.crediya.api;

import co.com.crediya.api.dtos.UserRequest;
import co.com.crediya.api.mapper.UserMapperApi;
import co.com.crediya.usecase.user.UserUseCase;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

@Slf4j
@Component
@RequiredArgsConstructor
public class Handler {
    private  final UserUseCase userUseCase;

    public Mono<ServerResponse> UserRegister(ServerRequest request) {
        log.info("Starting User Registration");
        return request.bodyToMono(UserRequest.class)
                .map(UserMapperApi::toModel)
                .flatMap(userUseCase::userRegister)
                .doOnSuccess(user -> log.info("User registered with id: {}", user.getId())) // 👈 aquí sí es User
                .map(UserMapperApi::toResponse)
                .flatMap(userResponse -> ServerResponse.ok()
                        .contentType(MediaType.APPLICATION_JSON)
                        .bodyValue(userResponse))
                .onErrorResume(e -> {
                    log.error("User register error", e);
                    return ServerResponse.badRequest()
                            .contentType(MediaType.APPLICATION_JSON)
                            .bodyValue("{\"error\":\"" + e.getMessage() + "\"}");
                });
    }
}
