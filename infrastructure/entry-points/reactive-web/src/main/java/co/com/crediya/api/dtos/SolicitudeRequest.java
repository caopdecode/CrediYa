package co.com.crediya.api.dtos;

import lombok.Data;

@Data
public class SolicitudeRequest {
    private Double amount;
    private String term;
    private String email;
    private String idStateFk;
    private String idTypeFk;
}
