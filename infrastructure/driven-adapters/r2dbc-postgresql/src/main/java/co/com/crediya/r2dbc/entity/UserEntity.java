package co.com.crediya.r2dbc.entity;


import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.time.LocalDate;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table("user_entity")
public class UserEntity {
    @Id
    @Column("id_user")
    private String id;

    @Column("names")
    private String names;

    @Column("lastnames")
    private String lastNames;

    @Column("email")
    private String email;

    @Column("document_id")
    private Integer document_id;

    @Column("contact")
    private String contact;

    @Column("id_rol")
    private String id_rol;

    @Column("salary")
    private Double salary;

    @Column("password")
    private String password;
}
