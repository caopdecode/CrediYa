package co.com.crediya.config;

import co.com.crediya.model.solicitude.gateways.SolicitudeRepository;
import co.com.crediya.model.type.gateways.TypeRepository;
import co.com.crediya.usecase.solicitude.SolicitudeUseCase;
import co.com.crediya.usecase.type.TypeUseCase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.FilterType;

@Configuration
@ComponentScan(basePackages = "co.com.crediya.usecase",
        includeFilters = {
                @ComponentScan.Filter(type = FilterType.REGEX, pattern = "^.+UseCase$")
        },
        useDefaultFilters = false)
public class UseCasesConfig {
    @Bean
    public SolicitudeUseCase solicitudeUseCase(SolicitudeRepository solicitudeRepository, TypeRepository typeRepository) {
        return new SolicitudeUseCase(solicitudeRepository, typeRepository);
    }

    @Bean
    public TypeUseCase typeUseCase(TypeRepository typeRepository) {
        return new TypeUseCase();
    }
}
