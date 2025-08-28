package co.com.crediya.api;

import co.com.crediya.api.dtos.UserRequest;
import co.com.crediya.api.mapper.UserMapperApi;
import co.com.crediya.usecase.user.UserUseCase;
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
    private  final UserUseCase userUseCase;

    public Mono<ServerResponse> UserRegister(ServerRequest request) {
        log.info("Starting User Registration");
        return request.bodyToMono(UserRequest.class)
                .map(UserMapperApi::toModel)
                .flatMap(userUseCase::userRegister)
                .doOnSuccess(user -> log.info("User registered with id: {}", user.getId())) // 👈 aquí sí es User
                .map(UserMapperApi::toResponse)
                .flatMap(userResponse -> ServerResponse
                        .status(HttpStatus.CREATED)
                        .contentType(MediaType.APPLICATION_JSON)
                        .bodyValue(userResponse))
                .onErrorResume(IllegalArgumentException.class, e -> {
                    if ("Email already registered".equals(e.getMessage())) {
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
