package co.com.crediya.r2dbc;

import co.com.crediya.model.solicitude.Solicitude;
import co.com.crediya.model.solicitude.gateways.SolicitudeRepository;
import co.com.crediya.model.type.Type;
import co.com.crediya.model.type.gateways.TypeRepository;
import co.com.crediya.r2dbc.entity.SolicitudeEntity;
import co.com.crediya.r2dbc.entity.TypeEntity;
import co.com.crediya.r2dbc.helper.ReactiveAdapterOperations;
import org.reactivecommons.utils.ObjectMapper;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

@Repository
public class TypeReactiveRepositoryAdapter extends ReactiveAdapterOperations<Type, TypeEntity, String, TypeReactiveRepository> implements TypeRepository {
    public TypeReactiveRepositoryAdapter(TypeReactiveRepository repository, ObjectMapper mapper) {
        /**
         *  Could be use mapper.mapBuilder if your domain model implement builder pattern
         *  super(repository, mapper, d -> mapper.mapBuilder(d,ObjectModel.ObjectModelBuilder.class).build());
         *  Or using mapper.map with the class of the object model
         */
        super(repository, mapper, d -> mapper.map(d, Type.class/* change for domain model */));
    }

    @Override
    public Mono<Boolean> existsById(String id) {
        return repository.existsById(id);
    }
}
