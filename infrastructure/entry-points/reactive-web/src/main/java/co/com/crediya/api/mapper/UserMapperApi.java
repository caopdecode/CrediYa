package co.com.crediya.api.mapper;

import co.com.crediya.api.dtos.UserRequest;
import co.com.crediya.api.dtos.UserResponse;
import co.com.crediya.model.user.User;

public class UserMapperApi {
    public static User toModel(UserRequest request) {
        return User.builder()
                .names(request.getNames())
                .lastNames(request.getLastNames())
                .birthDate(request.getBirthDate())
                .address(request.getAddress())
                .contact(request.getContact())
                .email(request.getEmail())
                .salary(request.getSalary())
                .build();
    }

    public static UserResponse toResponse(User user) {
        return UserResponse.builder()
                .id(user.getId())
                .names(user.getNames())
                .lastNames(user.getLastNames())
                .birthDate(user.getBirthDate())
                .address(user.getAddress())
                .contact(user.getContact())
                .email(user.getEmail())
                .salary(user.getSalary())
                .build();
    }
}
