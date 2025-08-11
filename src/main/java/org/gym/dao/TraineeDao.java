package org.gym.dao;

import org.gym.entity.Trainee;

import java.util.List;
import java.util.Optional;

public interface TraineeDao {
    Trainee create(Trainee t);

    Trainee update(Trainee t);

    Optional<Trainee> findById(Long id);

    Optional<Trainee> findByUsername(String username);

    List<Trainee> listAll();

    void delete(Long id);

    void setInitialId(long id);
}
