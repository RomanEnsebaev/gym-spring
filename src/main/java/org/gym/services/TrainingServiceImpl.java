package org.gym.services;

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

    @Autowired
    public void setTrainingDao(TrainingDao trainingDao){
        this.trainingDao = trainingDao;
    }

    @Override
    public Training createTraining(String name, String type, LocalDateTime date, int durationMinutes) {
        Training training = new Training();
        training.setName(name);
        training.setType(type);
        training.setDate(date);
        training.setDurationMinutes(durationMinutes);

        log.info("Starting to create trainee...");
        trainingDao.create(training);
        log.info("Trainee created successfully with ID: {}", training.getId());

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
