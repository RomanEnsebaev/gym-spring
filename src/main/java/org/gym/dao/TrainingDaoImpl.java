package org.gym.dao;

import org.gym.entity.Training;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class TrainingDaoImpl implements TrainingDao {

    private Map<Long, Training> storage;
    private Long idCounter = 0L;

    @Autowired
    @Qualifier("trainingStorage")
    public void setStorage(Map<Long, Training> storage) {
        this.storage = storage;
    }

    @Override
    public Training create(Training t) {
        if (t.getId() == null) {
            t.setId(++idCounter);
        }
        storage.put(t.getId(), t);
        return t;
    }

    @Override
    public Optional<Training> findById(Long id) {
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public Optional<Training> findByTrainingName(String name) {
        return storage.values().stream()
                .filter(a -> name.equals(a.getName()))
                .findFirst();
    }

    @Override
    public List<Training> listAll() {
        return new ArrayList<>(storage.values());
    }

    @Override
    public void setInitialId(long id) {
        this.idCounter = id;
    }
}
