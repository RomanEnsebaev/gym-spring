package org.gym.dao;

import org.gym.entity.Trainee;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class TraineeDaoImpl implements TraineeDao {

    private static final Logger log = LoggerFactory.getLogger(TraineeDaoImpl.class);

    private Map<Long, Trainee> storage;
    private Long idCounter = 0L;

    @Autowired
    @Qualifier("traineeStorage")
    public void setStorage(Map<Long, Trainee> storage) {
        this.storage = storage;
    }

    @Override
    public Trainee create(Trainee t) {
        if (t.getId() == null) {
            t.setId(++idCounter);
        }
        storage.put(t.getId(), t);
        log.debug("Trainee stored in map with ID: {}", t.getId());
        return t;
    }

    @Override
    public Trainee update(Trainee t) {
        if (!storage.containsKey(t.getId())) {
            throw new NoSuchElementException("Trainee not found");
        }
        storage.put(t.getId(), t);
        log.debug("Updated trainee with ID: {} stored in map", t.getId());
        return t;
    }

    @Override
    public Optional<Trainee> findById(Long id) {
        if (id == null) {
            log.error("findById called with null ID");
            throw new IllegalArgumentException("ID cannot be null");
        }
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public Optional<Trainee> findByUsername(String username) {
        if (username == null) {
            log.error("findByUsername called with null username");
            throw new IllegalArgumentException("Username cannot be null");
        }
        return storage.values().stream()
                .filter(a -> username.equals(a.getUsername()))
                .findFirst();
    }

    @Override
    public List<Trainee> listAll() {
        return new ArrayList<>(storage.values());
    }

    @Override
    public void delete(Long id) {
        if (id == null) {
            log.error("delete called with null ID");
            throw new IllegalArgumentException("ID cannot be null");
        }

        if (storage.containsKey(id)) {
            storage.remove(id);
            log.debug("Deleted entity with ID: {}", id);
        } else {
            log.warn("Attempted to delete non-existing entity with ID: {}", id);
        }
    }

    @Override
    public void setInitialId(long id) {
        this.idCounter = id;
    }
}
