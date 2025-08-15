package org.gym.services;

import org.gym.dao.TrainingDao;
import org.gym.entity.Training;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class TrainingServiceImpl implements TrainingService {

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

        trainingDao.create(training);

        return training;
    }

    @Override
    public Optional<Training> findById(Long id) {
        return trainingDao.findById(id);
    }

    @Override
    public Optional<Training> findByTrainingName(String name) {
        return trainingDao.findByTrainingName(name);
    }

    @Override
    public List<Training> listAll() {
        return trainingDao.listAll();
    }
}
