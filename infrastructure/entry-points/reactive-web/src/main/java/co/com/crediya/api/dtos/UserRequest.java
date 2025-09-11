package co.com.crediya.api.dtos;

import lombok.Data;

import java.time.LocalDate;

@Data
public class UserRequest {
    private String names;
    private String lastNames;
    private String email;
    private Integer document_id;
    private String contact;
    private String id_rol;
    private String password;
    private Double salary;
}
