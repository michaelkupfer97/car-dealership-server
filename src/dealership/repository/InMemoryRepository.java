package dealership.repository;

import java.util.*;
import java.util.function.Function;

public class InMemoryRepository<T, ID> {
    private final Map<ID, T> byId = new HashMap<>();

    private final Function<T, ID> idExtractor;
    private final Function<ID, RuntimeException> notFoundExceptionFactory;
    private final Function<ID, RuntimeException> duplicateExceptionFactory;

    public InMemoryRepository(
            Function<T, ID> idExtractor,
            Function<ID, RuntimeException> notFoundExceptionFactory,
            Function<ID, RuntimeException> duplicateExceptionFactory
    ) {
        this.idExtractor = Objects.requireNonNull(idExtractor);
        this.notFoundExceptionFactory = Objects.requireNonNull(notFoundExceptionFactory);
        this.duplicateExceptionFactory = Objects.requireNonNull(duplicateExceptionFactory);
    }

    public void add(T entity) {
        if (entity == null) throw new IllegalArgumentException("entity must not be null");

        ID id = idExtractor.apply(entity);
        if (id == null) throw new IllegalArgumentException("id must not be null");

        if (byId.containsKey(id)) throw duplicateExceptionFactory.apply(id);

        byId.put(id, entity);
    }

    public T findById(ID id) {
        if (id == null) throw new IllegalArgumentException("id must not be null");

        T entity = byId.get(id);
        if (entity == null) throw notFoundExceptionFactory.apply(id);

        return entity;
    }

    public List<T> findAll() {
        return new ArrayList<>(byId.values());
    }

    public void removeById(ID id) {
        if (id == null) throw new IllegalArgumentException("id must not be null");

        T removed = byId.remove(id);
        if (removed == null) throw notFoundExceptionFactory.apply(id);
    }
}
