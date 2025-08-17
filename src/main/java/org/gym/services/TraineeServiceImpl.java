package org.gym.services;

import org.gym.dao.TraineeDao;
import org.gym.entity.Trainee;
import org.gym.entity.Trainer;
import org.gym.utility.UserCredentialsGenerator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

@Service
public class TraineeServiceImpl implements TraineeService {

    private static final Logger log = LoggerFactory.getLogger(TraineeServiceImpl.class);

    private static final int PASSWORD_LENGTH = 10;
    private TraineeDao traineeDao;
    private UserCredentialsGenerator credentialsGenerator;

    @Autowired
    public void setTrainerDao(TraineeDao traineeDao) {
        this.traineeDao = traineeDao;
    }

    @Autowired
    public void setCredentialsGenerator(UserCredentialsGenerator credentialsGenerator) {
        this.credentialsGenerator = credentialsGenerator;
    }

    @Override
    public Trainee createTrainee(String firstName, String lastName, LocalDate dateOfBirth, String address) {

        String username = credentialsGenerator.generateUniqueUsername(firstName, lastName);
        String rawPassword = credentialsGenerator.generateRawPassword(PASSWORD_LENGTH);
        String hashedPassword = credentialsGenerator.encodePassword(rawPassword);

        Trainee trainee = new Trainee();
        trainee.setFirstName(firstName);
        trainee.setLastName(lastName);
        trainee.setDateOfBirth(dateOfBirth);
        trainee.setAddress(address);
        trainee.setUsername(username);
        trainee.setPassword(hashedPassword);

        log.info("Starting to create trainee...");
        traineeDao.create(trainee);
        log.info("Trainee created successfully with ID: {}", trainee.getId());
        return trainee;
    }

    @Override
    public Trainee updateTrainee(Long id, String firstName, String lastName, LocalDate dateOfBirth, String address) {
        if (!traineeDao.findById(id).isPresent()) {
            log.error("Trainee with ID {} not found for update", id);
            throw new IllegalArgumentException("Trainee not found");
        }
        Trainee trainee = traineeDao.findById(id).get();
        trainee.setFirstName(firstName);
        trainee.setLastName(lastName);
        trainee.setDateOfBirth(dateOfBirth);
        trainee.setAddress(address);
        Trainee updatedTrainee = traineeDao.update(trainee);
        log.info("Trainee with ID {} updated successfully", trainee.getId());
        return updatedTrainee;
    }

    @Override
    public void deleteTrainee(Trainee trainee) {
        traineeDao.delete(trainee.getId());
    }

    @Override
    public Optional<Trainee> findTraineeById(Long id) {
        return Optional.ofNullable(traineeDao.findById(id).orElseThrow(() -> {
            log.warn("Trainee not found in service for ID: {}", id);
            return new NoSuchElementException("Trainee not found");
        }));
    }

    @Override
    public Optional<Trainee> findTraineeByUsername(String username) {
        return Optional.ofNullable(traineeDao.findByUsername(username).orElseThrow(() -> {
            log.warn("Trainee not found in service for username: {}", username);
            return new NoSuchElementException("Trainee not found");
        }));
    }

    @Override
    public List<Trainee> listAll() {
        return traineeDao.listAll();
    }
}
