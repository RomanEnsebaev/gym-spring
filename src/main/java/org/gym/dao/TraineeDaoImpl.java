package org.gym.dao;

import org.gym.entity.Trainee;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class TraineeDaoImpl implements TraineeDao {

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
        return t;
    }

    @Override
    public Trainee update(Trainee t) {
        if (t.getId() == null || !storage.containsKey(t.getId())) {
            throw new IllegalArgumentException("Trainee not found for update: id = " + t.getId());
        }
        storage.put(t.getId(), t);
        return null;
    }

    @Override
    public Optional<Trainee> findById(Long id) {
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public Optional<Trainee> findByUsername(String username) {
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
        storage.remove(id);
    }

    @Override
    public void setInitialId(long id) {
        this.idCounter = id;
    }
}
