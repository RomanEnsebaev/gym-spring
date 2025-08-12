package org.gym.services;

import org.gym.entity.Trainer;

import java.util.List;
import java.util.Optional;

public interface TrainerService {
    Trainer createTrainer(String firstName, String lastName);
    Trainer updateTrainer(Trainer trainer);
    Optional<Trainer> findTrainerById(Long id);
    Optional<Trainer> findTrainerByUsername(String username);
    List<Trainer> listAll();
}
