package co.com.crediya.r2dbc.mapper;

import co.com.crediya.model.user.User;
import co.com.crediya.r2dbc.entity.UserEntity;

public class UserMapper {
    public static UserEntity toEntity(User user) {
        return UserEntity.builder()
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

    public static User toModel(UserEntity entity) {
        return User.builder()
                .id(entity.getId())
                .names(entity.getNames())
                .lastNames(entity.getLastNames())
                .birthDate(entity.getBirthDate())
                .address(entity.getAddress())
                .contact(entity.getContact())
                .email(entity.getEmail())
                .salary(entity.getSalary())
                .build();
    }
}
