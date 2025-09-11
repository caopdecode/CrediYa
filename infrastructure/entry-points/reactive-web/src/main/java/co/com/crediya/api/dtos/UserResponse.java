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
    private String email;
    private Integer document_id;
    private String contact;
    private String id_rol;
    private String password;
    private Double salary;
}

