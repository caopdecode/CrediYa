package co.com.crediya.api;

import co.com.crediya.api.dtos.UserRequest;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springdoc.core.annotations.RouterOperation;
import org.springdoc.core.annotations.RouterOperations;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.ServerResponse;

import static org.springframework.web.reactive.function.server.RequestPredicates.GET;
import static org.springframework.web.reactive.function.server.RequestPredicates.POST;
import static org.springframework.web.reactive.function.server.RouterFunctions.route;

@Configuration
public class RouterRest {
    @Bean
    @RouterOperations({
            @RouterOperation(
                    path = "/api/v1/usuarios",
                    produces = {MediaType.APPLICATION_JSON_VALUE},
                    method = RequestMethod.POST,
                    beanClass = Handler.class,
                    beanMethod = "UserRegister",
                    operation = @Operation(
                            operationId = "UserRegisterToDB",
                            summary = "User Register",
                            description = "Creates a new user validating his data",
                            requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(
                                    required = true,
                                    description = "Data of the user to register",
                                    content = @Content(schema = @Schema(implementation = UserRequest.class))
                            ),
                            responses = {
                                    @ApiResponse(
                                            responseCode = "201",
                                            description = "User Created Successfully",
                                            content = @Content(schema = @Schema(implementation = UserRequest.class))
                                    ),
                                    @ApiResponse(
                                            responseCode = "400",
                                            description = "Error on required field or format",
                                            content = @Content(schema = @Schema(example = "{ \"error\": \"Name is required\" }"))
                                    ),
                                    @ApiResponse(
                                            responseCode = "409",
                                            description = "Email already registered",
                                            content = @Content(schema = @Schema(example = "{ \"error\": \"Email already registered\" }"))
                                    )}))
    })
    public RouterFunction<ServerResponse> routerFunction(Handler handler) {
        return route(POST("/api/v1/usuarios"), handler::UserRegister);
    }
}
