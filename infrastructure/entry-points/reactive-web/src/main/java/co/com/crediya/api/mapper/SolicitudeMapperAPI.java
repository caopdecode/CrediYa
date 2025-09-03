package co.com.crediya.api.mapper;

import co.com.crediya.api.dtos.SolicitudeRequest;
import co.com.crediya.api.dtos.SolicitudeResponse;
import co.com.crediya.model.solicitude.Solicitude;

public class SolicitudeMapperAPI {
    public static Solicitude toModel(SolicitudeRequest request) {
        return Solicitude.builder()
                .amount(request.getAmount())
                .term(request.getTerm())
                .email(request.getEmail())
                .idStateFk(request.getIdStateFk())
                .idTypeFk(request.getIdTypeFk())
                .build();
    }

    public static SolicitudeResponse toResponse(Solicitude solicitude) {
        return SolicitudeResponse.builder()
                .idSolicitude(solicitude.getIdSolicitude())
                .amount(solicitude.getAmount())
                .term(solicitude.getTerm())
                .email(solicitude.getEmail())
                .idStateFk(solicitude.getIdStateFk())
                .idTypeFk(solicitude.getIdTypeFk())
                .build();
    }
}
