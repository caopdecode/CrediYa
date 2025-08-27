package co.com.crediya.api.dtos;

import lombok.Data;

import java.time.LocalDate;

@Data
public class UserRequest {
    private String names;
    private String lastNames;
    private LocalDate birthDate;
    private String address;
    private String contact;
    private String email;
    private Double salary;
}
