package org.gym.dao;

import org.gym.entity.Training;

import java.util.List;
import java.util.Optional;

public interface TrainingDao {
    Training create(Training t);

    Optional<Training> findById(Long id);

    Optional<Training> findByTrainingName(String name);

    List<Training> listAll();

    void setInitialId(long id);
}
