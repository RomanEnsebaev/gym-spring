package org.gym.services;

import org.gym.dao.TrainerDao;
import org.gym.entity.Trainer;
import org.gym.utility.UserCredentialsGenerator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TrainerServiceImpl implements TrainerService {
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

        trainerDao.create(trainer);

        return trainer;
    }

    @Override
    public Trainer updateTrainer(Trainer trainer) {
        return trainerDao.update(trainer);
    }

    @Override
    public Optional<Trainer> findTrainerById(Long id) {
        return trainerDao.findById(id);
    }

    @Override
    public Optional<Trainer> findTrainerByUsername(String username) {
        return trainerDao.findByUsername(username);
    }

    @Override
    public List<Trainer> listAll() {
        return trainerDao.listAll();
    }
}
