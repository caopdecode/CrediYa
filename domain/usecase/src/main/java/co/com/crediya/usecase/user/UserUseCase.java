package co.com.crediya.usecase.user;

import co.com.crediya.model.user.User;
import co.com.crediya.model.user.gateways.UserRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

import java.util.Objects;
import java.util.UUID;
import java.util.regex.Pattern;

@RequiredArgsConstructor
public class UserUseCase {
    private final UserRepository userRepository;

    public Mono<User> userRegister(User user){

        if(Objects.isNull(user.getNames()) || user.getNames().isBlank()) {
            return Mono.error(new IllegalArgumentException("Name is required"));
        }

        if(Objects.isNull(user.getLastNames()) || user.getLastNames().isBlank()){
            return Mono.error(new IllegalArgumentException("Last name is required"));
        }

        if(Objects.isNull(user.getEmail()) || user.getEmail().isBlank()){
            return Mono.error(new IllegalArgumentException("Email is required"));
        }

        if(!validEmail(user.getEmail())){
            return Mono.error(new IllegalArgumentException("Invalid email format"));
        }

        if(Objects.isNull(user.getDocument_id()) || user.getDocument_id().toString().isBlank()){
            return Mono.error(new IllegalArgumentException("Document ID is required"));
        }

        if(Objects.isNull(user.getContact()) || user.getContact().isBlank()){
            return Mono.error(new IllegalArgumentException("Contact is required"));
        }

        if(Objects.isNull(user.getId_rol()) || user.getId_rol().isBlank()){
            return Mono.error(new IllegalArgumentException("Rol ID is required"));
        }

        if(Objects.isNull(user.getPassword()) || user.getPassword().isBlank()){
            return Mono.error(new IllegalArgumentException("Password is required"));
        }

        if(Objects.isNull(user.getSalary()) || user.getSalary() < 1423500 || user.getSalary() > 15000000){
            return Mono.error(new IllegalArgumentException("Salary have to be between 1423500 and 15.000.000"));
        }

        return userRepository.findByEmail(user.getEmail())
                .flatMap(existing -> Mono.<User>error(new IllegalArgumentException("Email already registered")))
                .switchIfEmpty(userRepository.saveUser(user));
    }

    private boolean validEmail(String email){
        String emailValidation = "^[A-Za-z0-9+_.-]+@(.+)$";
        return Pattern.compile(emailValidation).matcher(email).matches();
    }
}
