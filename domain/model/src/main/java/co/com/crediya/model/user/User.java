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
    private LocalDate birthDate;
    private String address;
    private String contact;
    private String email;
    private Double salary;
}
