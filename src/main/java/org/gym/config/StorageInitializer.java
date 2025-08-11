package org.gym.config;

import java.io.IOException;
import java.util.Map;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.annotation.PostConstruct;
import org.apache.logging.log4j.message.ObjectMessage;
import org.gym.dao.TraineeDao;
import org.gym.dao.TrainerDao;
import org.gym.dao.TrainingDao;
import org.gym.entity.Trainee;
import org.gym.entity.Trainer;
import org.gym.entity.Training;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;


public class StorageInitializer {
    @Value("${data.file.path}")
    private Resource dataFile; // Spring сам подставит ресурс по пути

    @Autowired
    private TrainerDao trainerDao;

    @Autowired
    private TraineeDao traineeDao;

    @Autowired
    private TrainingDao trainingDao;

    @PostConstruct
    public void init() throws IOException {
        ObjectMapper mapper = new ObjectMapper();

        JsonNode root = mapper.readTree(dataFile.getInputStream());

        Trainer[] trainers = mapper.treeToValue(root.get("trainers"), Trainer[].class);
        for (Trainer t : trainers) {
            trainerDao.create(t);
        }

        Trainee[] trainees = mapper.treeToValue(root.get("trainees"), Trainee[].class);
        for (Trainee tr : trainees) {
            traineeDao.create(tr);
        }

        Training[] trainings = mapper.treeToValue(root.get("trainings"), Training[].class);
        for (Training trn : trainings) {
            trainingDao.create(trn);
        }

        trainerDao.setInitialId(
                trainerDao.listAll().stream()
                        .mapToLong(Trainer::getId)
                        .max()
                        .orElse(0L)
        );

        traineeDao.setInitialId(
                traineeDao.listAll().stream()
                        .mapToLong(Trainee::getId)
                        .max()
                        .orElse(0L)
        );

        trainingDao.setInitialId(
                trainingDao.listAll().stream()
                        .mapToLong(Training::getId)
                        .max()
                        .orElse(0L)
        );
    }

}
