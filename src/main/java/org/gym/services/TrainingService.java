package org.gym.services;

import org.gym.entity.Training;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface TrainingService {
    Training createTraining(String name, String type, LocalDateTime date, int durationMinutes, Long trainerId, Long traineeId);

    Optional<Training> findById(Long id);

    Optional<Training> findByTrainingName(String name);

    List<Training> listAll();
}
