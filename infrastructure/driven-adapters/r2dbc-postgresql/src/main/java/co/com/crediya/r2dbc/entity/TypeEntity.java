package co.com.crediya.r2dbc.entity;

import jakarta.persistence.*;
import lombok.*;
@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TypeEntity {
        @Id
        @GeneratedValue(strategy = GenerationType.UUID)
        private String idType;

        @Column(nullable = false)
        private Double name;

        @Column(nullable = false)
        private String description;
}
