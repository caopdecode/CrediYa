package co.com.crediya.r2dbc.entity;



import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table("type_entity")
public class TypeEntity {

        @Id
        @Column("loan_id_type")
        private String idType;

        @Column("name")
        private String name;

        @Column("min_amount")
        private Double minAmount;

        @Column("max_amount")
        private Double maxAmount;

        @Column("interest_rate")
        private Double interestRate;

        @Column("automatic_validation")
        private String automaticValidation;
}
