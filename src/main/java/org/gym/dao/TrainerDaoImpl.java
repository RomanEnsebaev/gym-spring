package org.gym.dao;

import org.gym.entity.Trainer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class TrainerDaoImpl implements TrainerDao {

    private static final Logger log = LoggerFactory.getLogger(TraineeDaoImpl.class);

    private Map<Long, Trainer> storage;
    private Long idCounter = 0L;

    @Autowired
    @Qualifier("trainerStorage")
    public void setStorage(Map<Long, Trainer> storage) {
        this.storage = storage;
    }

    @Override
    public Trainer create(Trainer t) {
        if (t.getId() == null) {
            t.setId(++idCounter);
        }
        storage.put(t.getId(), t);
        log.debug("Trainer stored in map with ID: {}", t.getId());
        return t;
    }

    @Override
    public Trainer update(Trainer t) {
        if (!storage.containsKey(t.getId())) {
            throw new NoSuchElementException("Trainer not found");
        }
        storage.put(t.getId(), t);
        log.debug("Updated trainee with ID: {} stored in map", t.getId());
        return t;
    }

    @Override
    public Optional<Trainer> findById(Long id) {
        if (id == null) {
            log.error("findById called with null ID");
            throw new IllegalArgumentException("ID cannot be null");
        }
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public Optional<Trainer> findByUsername(String username) {
        if (username == null) {
            log.error("findByUsername called with null username");
            throw new IllegalArgumentException("Username cannot be null");
        }
        return storage.values().stream()
                .filter(a -> username.equals(a.getUsername()))
                .findFirst();
    }

    @Override
    public List<Trainer> listAll() {
        return new ArrayList<>(storage.values());
    }

    @Override
    public void setInitialId(long id) {
        this.idCounter = id;
    }
}
