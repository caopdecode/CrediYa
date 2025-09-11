package co.com.crediya.r2dbc.mapper;

import co.com.crediya.model.user.User;
import co.com.crediya.r2dbc.entity.UserEntity;

public class UserMapper {
    public static UserEntity toEntity(User user) {
        return UserEntity.builder()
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

    public static User toModel(UserEntity entity) {
        return User.builder()
                .id(entity.getId())
                .names(entity.getNames())
                .lastNames(entity.getLastNames())
                .email(entity.getEmail())
                .document_id(entity.getDocument_id())
                .contact(entity.getContact())
                .id_rol(entity.getId_rol())
                .password(entity.getPassword())
                .salary(entity.getSalary())
                .build();
    }
}
