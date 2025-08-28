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
                .birthDate(LocalDate.of(1990, 1, 1))
                .address("Street 123")
                .contact("3001234567")
                .email("john.doe@test.com")
                .salary(2000000.0)
                .build();
    }

    private UserRequest buildValidRequest() {
        UserRequest request = new UserRequest();
        request.setNames("John");
        request.setLastNames("Doe");
        request.setBirthDate(LocalDate.of(1990, 1, 1));
        request.setAddress("Street 123");
        request.setContact("3001234567");
        request.setEmail("john.doe@test.com");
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
        invalidRequest.setNames(""); // 👈 Campo vacío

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
        invalidRequest.setEmail("invalid-email"); // 👈 Email mal formateado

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
