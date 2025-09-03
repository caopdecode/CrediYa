package co.com.crediya.r2dbc.mapper;

import co.com.crediya.model.solicitude.Solicitude;
import co.com.crediya.r2dbc.entity.SolicitudeEntity;

public class SolicitudeMapper {
    public static SolicitudeEntity toEntity(Solicitude solicitude) {
        return SolicitudeEntity.builder()
                .idSolicitude(solicitude.getIdSolicitude())
                .amount(solicitude.getAmount())
                .term(solicitude.getTerm())
                .email(solicitude.getEmail())
                .idStateFk(solicitude.getIdStateFk())
                .idTypeFk(solicitude.getIdTypeFk())
                .build();
    }

    public static Solicitude toModel(SolicitudeEntity entity) {
        return Solicitude.builder()
                .idSolicitude(entity.getIdSolicitude())
                .amount(entity.getAmount())
                .term(entity.getTerm())
                .email(entity.getEmail())
                .idStateFk(entity.getIdStateFk())
                .idTypeFk(entity.getIdTypeFk())
                .build();
    }
}
