package org.gym.services;

import org.gym.entity.Trainee;

import java.util.List;
import java.util.Optional;

public interface TraineeService {
    Trainee createTrainee(String firstName, String lastName);
    Trainee updateTrainee(Trainee trainee);
    void deleteTrainee(Trainee trainee);
    Optional<Trainee> findTraineeById(Long id);
    Optional<Trainee> findTraineeByUsername(String username);
    List<Trainee> listAll();
}
