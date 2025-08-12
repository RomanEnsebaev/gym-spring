package org.gym.services;

import org.gym.dao.TraineeDao;
import org.gym.entity.Trainee;
import org.gym.utility.UserCredentialsGenerator;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Optional;

public class TraineeServiceImpl implements TraineeService {
    private final static int PASSWORD_LENGTH = 10;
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
    public Trainee createTrainee(String firstName, String lastName) {
        String username = credentialsGenerator.generateUniqueUsername(firstName, lastName);
        String rawPassword = credentialsGenerator.generateRawPassword(PASSWORD_LENGTH);
        String hashedPassword = credentialsGenerator.encodePassword(rawPassword);

        Trainee trainee = new Trainee();
        trainee.setFirstName(firstName);
        trainee.setLastName(lastName);
        trainee.setUsername(username);
        trainee.setPassword(hashedPassword);

        traineeDao.create(trainee);

        return trainee;
    }

    @Override
    public Trainee updateTrainee(Trainee trainee) {
        return traineeDao.update(trainee);
    }

    @Override
    public void deleteTrainee(Trainee trainee) {
        traineeDao.delete(trainee.getId());
    }

    @Override
    public Optional<Trainee> findTraineeById(Long id) {
        return traineeDao.findById(id);
    }

    @Override
    public Optional<Trainee> findTraineeByUsername(String username) {
        return traineeDao.findByUsername(username);
    }

    @Override
    public List<Trainee> listAll() {
        return traineeDao.listAll();
    }
}
