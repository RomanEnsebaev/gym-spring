package org.gym.dao;

import org.gym.entity.Trainer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class TrainerDaoImpl implements TrainerDao {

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
        return t;
    }

    @Override
    public Trainer update(Trainer t) {
        if (t.getId() == null || !storage.containsKey(t.getId())) {
            throw new IllegalArgumentException("Trainer not found for update: id = " + t.getId());
        }
        storage.put(t.getId(), t);
        return null;
    }

    @Override
    public Optional<Trainer> findById(Long id) {
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public Optional<Trainer> findByUsername(String username) {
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
