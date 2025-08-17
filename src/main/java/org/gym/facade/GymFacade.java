package org.gym.facade;

import org.gym.entity.Trainee;
import org.gym.entity.Trainer;
import org.gym.entity.Training;
import org.gym.services.TraineeService;
import org.gym.services.TrainerService;
import org.gym.services.TrainingService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

@Component
public class GymFacade {

    private static final Logger log = LoggerFactory.getLogger(GymFacade.class);

    private final TrainerService trainerService;
    private final TraineeService traineeService;
    private final TrainingService trainingService;

    public GymFacade(TrainerService trainerService, TraineeService traineeService, TrainingService trainingService) {
        this.trainerService = trainerService;
        this.traineeService = traineeService;
        this.trainingService = trainingService;
    }

    public Trainer createTrainer(String firstName, String lastName, String specialization) {
        log.info("Facade: creating trainer {} {}", firstName, lastName);
        return trainerService.createTrainer(firstName, lastName, specialization);
    }

    public Trainer updateTrainer(Long id, String firstName, String lastName, String specialization){
        log.info("Facade: updating trainer with ID: {}", id);
        return trainerService.updateTrainer(id, firstName, lastName, specialization);
    }

    public Trainer findTrainerById(Long id) {
        log.debug("Facade: getting trainer by ID {}", id);
        return trainerService.findTrainerById(id).get();
    }

    public List<Trainer> listAllTrainers() {
        log.debug("Facade: listing all trainers");
        return trainerService.listAll();
    }

    public Trainee createTrainee(Trainee trainee) {
        log.info("Facade: creating trainee {}", trainee.getLastName());
        return traineeService.createTrainee(trainee.getFirstName(),trainee.getLastName(),trainee.getDateOfBirth(),trainee.getAddress());
    }

    public Trainee updateTrainee(Long id, String firstName, String lastName, LocalDate dateOfBirth, String address){
        log.info("Facade: updating trainee with ID: {}", id);
        return traineeService.updateTrainee(id, firstName, lastName, dateOfBirth, address);
    }

    public Trainee findTraineeById(Long id) {
        log.debug("Facade: getting trainee by ID {}", id);
        return traineeService.findTraineeById(id).get();
    }

    public List<Trainee> listAllTrainees() {
        log.debug("Facade: listing all trainees");
        return traineeService.listAll();
    }

    public void deleteTrainee(Trainee trainee) {
        log.info("Facade: deleting trainee with ID {}", trainee.getId());
        traineeService.deleteTrainee(trainee);
    }

    public Training createTraining(Training training) {
        log.info("Facade: creating training {}", training.getName());
        return trainingService.createTraining(training.getName(),training.getType(),training.getDate(),training.getDurationMinutes(), training.getTrainerId(), training.getTraineeId());
    }

    public Training findTrainingById(Long id) {
        log.debug("Facade: getting training by ID {}", id);
        return trainingService.findById(id).get();
    }

}
