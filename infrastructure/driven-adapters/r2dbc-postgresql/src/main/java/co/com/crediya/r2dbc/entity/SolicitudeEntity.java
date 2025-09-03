package co.com.crediya.r2dbc.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class SolicitudeEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String idSolicitude;

    @Column(nullable = false)
    private Double amount;

    @Column(nullable = false)
    private String term;

    @Column(nullable = false)
    private String email;

    @Column(nullable = false)
    private String idStateFk;

    @Column(nullable = false)
    private String idTypeFk;
}
