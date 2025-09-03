package co.com.crediya.api.dtos;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class SolicitudeResponse {
    private String idSolicitude;
    private Double amount;
    private String term;
    private String email;
    private String idStateFk;
    private String idTypeFk;
}
