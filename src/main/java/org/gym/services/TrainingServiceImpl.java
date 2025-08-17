package org.gym.services;

import org.gym.dao.TraineeDao;
import org.gym.dao.TrainerDao;
import org.gym.dao.TrainingDao;
import org.gym.entity.Training;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

@Service
public class TrainingServiceImpl implements TrainingService {

    private static final Logger log = LoggerFactory.getLogger(TrainingServiceImpl.class);

    TrainingDao trainingDao;
    TrainerDao trainerDao;
    TraineeDao traineeDao;

    @Autowired
    public void setTrainingDao(TrainingDao trainingDao,TrainerDao trainerDao, TraineeDao traineeDao){
        this.trainingDao = trainingDao;
        this.trainerDao = trainerDao;
        this.traineeDao = traineeDao;
    }

    @Override
    public Training createTraining(String name, String type, LocalDateTime date, int durationMinutes, Long trainerId, Long traineeId) {

        trainerDao.findById(trainerId)
                .orElseThrow(() -> new NoSuchElementException("Trainer not found with ID " + trainerId));
        traineeDao.findById(traineeId)
                .orElseThrow(() -> new NoSuchElementException("Trainee not found with ID " + traineeId));

        Training training = new Training();
        training.setName(name);
        training.setType(type);
        training.setDate(date);
        training.setDurationMinutes(durationMinutes);
        training.setTrainerId(trainerId);
        training.setTraineeId(traineeId);

        log.info("Starting to create training...");
        trainingDao.create(training);
        log.info("training created successfully with ID: {}", training.getId());

        return training;
    }

    @Override
    public Optional<Training> findById(Long id) {
        return Optional.ofNullable(trainingDao.findById(id).orElseThrow(() -> {
            log.warn("Training not found in service for ID: {}", id);
            return new NoSuchElementException("Training not found");
        }));
    }

    @Override
    public Optional<Training> findByTrainingName(String name) {
        return Optional.ofNullable(trainingDao.findByTrainingName(name).orElseThrow(() -> {
            log.warn("Training not found in service for username: {}", name);
            return new NoSuchElementException("Training not found");
        }));
    }

    @Override
    public List<Training> listAll() {
        return trainingDao.listAll();
    }
}
