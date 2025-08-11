package org.gym.dao;

import org.gym.entity.Trainer;

import java.util.List;
import java.util.Optional;

public interface TrainerDao {
    Trainer create(Trainer t);

    Trainer update(Trainer t);

    Optional<Trainer> findById(Long id);

    Optional<Trainer> findByUsername(String username);

    List<Trainer> listAll();

    void setInitialId(long id);
}
