package co.com.crediya.api;

import co.com.crediya.api.dtos.UserRequest;
import co.com.crediya.model.user.User;
import co.com.crediya.usecase.user.UserUseCase;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.reactive.WebFluxTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.web.reactive.server.WebTestClient;
import reactor.core.publisher.Mono;

import java.time.LocalDate;

import static org.mockito.ArgumentMatchers.any;

@ContextConfiguration(classes = {RouterRest.class, Handler.class})
@WebFluxTest
class RouterRestTest {

    @Autowired
    private WebTestClient webTestClient;

    @MockBean
    private UserUseCase userUseCase;

    private User buildValidUser() {
        return User.builder()
                .id("123")
                .names("John")
                .lastNames("Doe")
                .email("john.doe@test.com")
                .document_id(1098274567)
                .contact("3001234567")
                .id_rol("1")
                .password("password")
                .salary(2000000.0)
                .build();
    }

    private UserRequest buildValidRequest() {
        UserRequest request = new UserRequest();
        request.setNames("John");
        request.setLastNames("Doe");
        request.setEmail("john.doe@test.com");
        request.setDocument_id(1098274567);
        request.setContact("3001234567");
        request.setId_rol("1");
        request.setPassword("password");
        request.setSalary(2000000.0);
        return request;
    }

    @Test
    void testCreateUserSuccessfully() {
        User user = buildValidUser();
        Mockito.when(userUseCase.userRegister(any(User.class)))
                .thenReturn(Mono.just(user));

        webTestClient.post()
                .uri("/api/v1/usuarios")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(buildValidRequest())
                .exchange()
                .expectStatus().isCreated()
                .expectBody()
                .jsonPath("$.id").isEqualTo("123")
                .jsonPath("$.email").isEqualTo("john.doe@test.com");
    }

    @Test
    void testEmptyFieldShouldReturnBadRequest() {
        UserRequest invalidRequest = buildValidRequest();
        invalidRequest.setNames("");

        Mockito.when(userUseCase.userRegister(any(User.class)))
                .thenReturn(Mono.error(new IllegalArgumentException("Name is required")));

        webTestClient.post()
                .uri("/api/v1/usuarios")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(invalidRequest)
                .exchange()
                .expectStatus().isBadRequest()
                .expectBody()
                .jsonPath("$.error").isEqualTo("Name is required");
    }

    @Test
    void testEmailAlreadyRegisteredShouldReturnConflict() {
        UserRequest request = buildValidRequest();

        Mockito.when(userUseCase.userRegister(any(User.class)))
                .thenReturn(Mono.error(new IllegalArgumentException("Email already registered")));

        webTestClient.post()
                .uri("/api/v1/usuarios")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(request)
                .exchange()
                .expectStatus().isEqualTo(409)
                .expectBody()
                .jsonPath("$.error").isEqualTo("Email already registered");
    }

    @Test
    void testInvalidEmailShouldReturnBadRequest() {
        UserRequest invalidRequest = buildValidRequest();
        invalidRequest.setEmail("invalid-email");

        Mockito.when(userUseCase.userRegister(any(User.class)))
                .thenReturn(Mono.error(new IllegalArgumentException("Invalid email format")));

        webTestClient.post()
                .uri("/api/v1/usuarios")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(invalidRequest)
                .exchange()
                .expectStatus().isBadRequest()
                .expectBody()
                .jsonPath("$.error").isEqualTo("Invalid email format");
    }
}
