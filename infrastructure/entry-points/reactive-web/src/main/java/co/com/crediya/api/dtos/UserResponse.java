package co.com.crediya.api.dtos;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;

@Data
@Builder
public class UserResponse {
    private String id;
    private String names;
    private String lastNames;
    private LocalDate birthDate;
    private String address;
    private String contact;
    private String email;
    private Double salary;
}

