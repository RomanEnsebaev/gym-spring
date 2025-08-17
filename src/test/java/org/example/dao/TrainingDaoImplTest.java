package org.example.dao;

import org.gym.dao.TrainingDao;
import org.gym.dao.TrainingDaoImpl;
import org.gym.entity.Training;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

public class TrainingDaoImplTest {
    private TrainingDaoImpl trainingDao;

    @BeforeEach
    void setUp() {
        trainingDao = new TrainingDaoImpl();
        trainingDao.setStorage(new HashMap<>());
    }

    @Test
    void create_shouldAssignIdAndSave() {
        Training training = new Training();
        training.setName("Morning Workout");

        Training saved = trainingDao.create(training);

        assertNotNull(saved.getId());
        assertEquals("Morning Workout", saved.getName());
        assertTrue(trainingDao.findById(saved.getId()).isPresent());
    }

    @Test
    void findById_shouldReturnEmpty_whenNotFound() {
        assertTrue(trainingDao.findById(999L).isEmpty());
    }

    @Test
    void findByTrainingName_shouldReturnTraining_whenExists() {
        Training training = new Training();
        training.setName("Boxing");
        trainingDao.create(training);

        Optional<Training> found = trainingDao.findByTrainingName("Boxing");

        assertTrue(found.isPresent());
        assertEquals("Boxing", found.get().getName());
    }

    @Test
    void findByTrainingName_shouldReturnEmpty_whenNotExists() {
        assertTrue(trainingDao.findByTrainingName("NoSuchTraining").isEmpty());
    }

    @Test
    void listAll_shouldReturnAllTrainings() {
        Training training1 = new Training();
        training1.setName("Cardio");
        training1.setType("Fitness");
        training1.setDate(LocalDateTime.now());
        training1.setDurationMinutes(60);
        training1.setTrainerId(1L);
        training1.setTraineeId(2L);
        trainingDao.create(training1);

        Training training2 = new Training();
        training2.setName("Yoga");
        training2.setType("Relax");
        training2.setDate(LocalDateTime.now());
        training2.setDurationMinutes(45);
        training2.setTrainerId(1L);
        training2.setTraineeId(3L);
        trainingDao.create(training2);

        List<Training> trainings = trainingDao.listAll();

        assertEquals(2, trainings.size());
    }

    @Test
    void listAll_shouldReturnCopyNotLiveReference() {
        Training training1 = new Training();
        training1.setName("Cardio");
        training1.setType("Fitness");
        training1.setDate(LocalDateTime.now());
        training1.setDurationMinutes(60);
        training1.setTrainerId(1L);
        training1.setTraineeId(2L);
        trainingDao.create(training1);

        List<Training> list1 = trainingDao.listAll();
        List<Training> list2 = trainingDao.listAll();

        assertEquals(list1, list2);
        assertNotSame(list1, list2);

        list1.clear();
        assertEquals(1, trainingDao.listAll().size());
    }

    @Test
    void setInitialId_shouldAffectNextGeneratedId() {
        trainingDao.setInitialId(50);

        Training training = new Training();
        trainingDao.create(training);

        assertEquals(51L, training.getId());
    }
}
