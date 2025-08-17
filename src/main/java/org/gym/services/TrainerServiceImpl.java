package org.gym.services;

import org.gym.dao.TrainerDao;
import org.gym.entity.Trainer;
import org.gym.utility.UserCredentialsGenerator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

@Service
public class TrainerServiceImpl implements TrainerService {
    private static final Logger log = LoggerFactory.getLogger(TrainerServiceImpl.class);
    private static final int PASSWORD_LENGTH = 10;

    private TrainerDao trainerDao;
    private UserCredentialsGenerator credentialsGenerator;

    @Autowired
    public void setTrainerDao(TrainerDao trainerDao) {
        this.trainerDao = trainerDao;
    }

    @Autowired
    public void setCredentialsGenerator(UserCredentialsGenerator credentialsGenerator) {
        this.credentialsGenerator = credentialsGenerator;
    }

    @Override
    public Trainer createTrainer(String firstName, String lastName, String specialization) {
        String username = credentialsGenerator.generateUniqueUsername(firstName, lastName);
        String rawPassword = credentialsGenerator.generateRawPassword(PASSWORD_LENGTH);
        String hashedPassword = credentialsGenerator.encodePassword(rawPassword);

        Trainer trainer = new Trainer();
        trainer.setFirstName(firstName);
        trainer.setLastName(lastName);
        trainer.setSpecialization(specialization);
        trainer.setUsername(username);
        trainer.setPassword(hashedPassword);

        log.info("Starting to create trainer...");
        trainerDao.create(trainer);
        log.info("Trainer created successfully with ID: {}", trainer.getId());

        return trainer;
    }

    @Override
    public Trainer updateTrainer(Long id, String firstName, String lastName, String specialization) {
        if (!trainerDao.findById(id).isPresent()) {
            log.error("Trainee with ID {} not found for update", id);
            throw new IllegalArgumentException("Trainee not found");
        }

        Trainer trainer = trainerDao.findById(id).get();
        trainer.setFirstName(firstName);
        trainer.setLastName(lastName);
        trainer.setSpecialization(specialization);
        Trainer updatedTrainer = trainerDao.update(trainer);
        log.info("Trainee with ID {} updated successfully", id);
        return updatedTrainer;
    }

    @Override
    public Optional<Trainer> findTrainerById(Long id) {
        return Optional.ofNullable(trainerDao.findById(id).orElseThrow(() -> {
            log.warn("Trainer not found in service for ID: {}", id);
            return new NoSuchElementException("Trainer not found");
        }));
    }

    @Override
    public Optional<Trainer> findTrainerByUsername(String username) {
        return Optional.ofNullable(trainerDao.findByUsername(username).orElseThrow(() -> {
            log.warn("Trainer not found in service for username: {}", username);
            return new NoSuchElementException("Trainer not found");
        }));
    }

    @Override
    public List<Trainer> listAll() {
        return trainerDao.listAll();
    }
}
