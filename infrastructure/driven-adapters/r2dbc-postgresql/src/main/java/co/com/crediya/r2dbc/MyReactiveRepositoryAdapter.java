package co.com.crediya.r2dbc;

import co.com.crediya.model.solicitude.Solicitude;
import co.com.crediya.model.solicitude.gateways.SolicitudeRepository;
import co.com.crediya.r2dbc.entity.SolicitudeEntity;
import co.com.crediya.r2dbc.helper.ReactiveAdapterOperations;
import co.com.crediya.r2dbc.mapper.SolicitudeMapper;
import org.reactivecommons.utils.ObjectMapper;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

@Repository
public class MyReactiveRepositoryAdapter extends ReactiveAdapterOperations<Solicitude, SolicitudeEntity, String, MyReactiveRepository> implements SolicitudeRepository {
    public MyReactiveRepositoryAdapter(MyReactiveRepository repository, ObjectMapper mapper) {
        /**
         *  Could be use mapper.mapBuilder if your domain model implement builder pattern
         *  super(repository, mapper, d -> mapper.mapBuilder(d,ObjectModel.ObjectModelBuilder.class).build());
         *  Or using mapper.map with the class of the object model
         */
        super(repository, mapper, d -> mapper.map(d, Solicitude.class/* change for domain model */));
    }

    @Override
    public Mono<Solicitude> saveSolicitude(Solicitude solicitude) {
        SolicitudeEntity entity = SolicitudeMapper.toEntity(solicitude);
        return repository.save(entity)
                .map(SolicitudeMapper::toModel);
    }

    @Override
    public Mono<Solicitude> findByEmail(String email) {
        return repository.findByEmail(email);
    }
}
