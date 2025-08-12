package org.gym.config;

import java.io.IOException;
import java.util.Arrays;

import com.fasterxml.jackson.databind.*;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import jakarta.annotation.PostConstruct;
import org.gym.dao.*;
import org.gym.entity.*;
import org.springframework.beans.factory.annotation.*;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Component;

@Component
public class StorageInitializer {
    @Value("${data.file.path}")
    private Resource dataFile;

    @Autowired
    private TrainerDao trainerDao;

    @Autowired
    private TraineeDao traineeDao;

    @Autowired
    private TrainingDao trainingDao;

    public StorageInitializer() {
        System.out.println("StorageInitializer bean created");
    }

    @PostConstruct
    public void init() throws IOException {

        System.out.println("=== INIT START ===");

        ObjectMapper mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule());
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
