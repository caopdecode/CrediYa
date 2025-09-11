package co.com.crediya.api.mapper;

import co.com.crediya.api.dtos.UserRequest;
import co.com.crediya.api.dtos.UserResponse;
import co.com.crediya.model.user.User;

public class UserMapperApi {
    public static User toModel(UserRequest request) {
        return User.builder()
                .names(request.getNames())
                .lastNames(request.getLastNames())
                .email(request.getEmail())
                .document_id(request.getDocument_id())
                .contact(request.getContact())
                .id_rol(request.getId_rol())
                .password(request.getPassword())
                .salary(request.getSalary())
                .build();
    }

    public static UserResponse toResponse(User user) {
        return UserResponse.builder()
                .id(user.getId())
                .names(user.getNames())
                .lastNames(user.getLastNames())
                .email(user.getEmail())
                .document_id(user.getDocument_id())
                .contact(user.getContact())
                .id_rol(user.getId_rol())
                .password(user.getPassword())
                .salary(user.getSalary())
                .build();
    }
}
