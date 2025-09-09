package co.com.crediya.r2dbc.entity;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table("solicitude_entity")
public class SolicitudeEntity {
    @Id
    @Column("solicitue_id")
    private String idSolicitude;

    @Column("amount")
    private Double amount;

    @Column("term")
    private String term;

    @Column("email")
    private String email;

    @Column("state_id_fk")
    private String idStateFk;

    @Column("loan_type_id_fk")
    private String idTypeFk;
}
