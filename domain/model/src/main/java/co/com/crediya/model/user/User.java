package co.com.crediya.model.user;
import lombok.*;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class User {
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
