package org.example.services;

import org.gym.dao.*;
import org.gym.entity.Trainee;
import org.gym.entity.Trainer;
import org.gym.entity.Training;
import org.gym.services.TrainingServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.mockito.Mockito.when;

public class TrainingServiceImplTest {

    private TrainingDao trainingDao;
    private TrainingServiceImpl trainingService;
    private TrainerDao trainerDao;
    private TraineeDao traineeDao;

    @BeforeEach
    void setUp(){
        trainingDao = mock(TrainingDao.class);
        traineeDao = mock(TraineeDao.class);
        trainerDao = mock(TrainerDao.class);
        trainingService = new TrainingServiceImpl();
        trainingService.setTrainingDao(trainingDao, trainerDao, traineeDao);
    }

    @Test
    void createTrainee_shouldCreateNewTraining_andSave(){

        Long trainerId = 1L;
        Long traineeId = 2L;

        Trainer trainer = new Trainer();
        trainer.setId(trainerId);
        Trainee trainee = new Trainee();
        trainee.setId(traineeId);

        when(trainerDao.findById(trainerId)).thenReturn(Optional.of(trainer));
        when(traineeDao.findById(traineeId)).thenReturn(Optional.of(trainee));
        when(trainingDao.create(any())).thenAnswer(inv -> {
            Training t = inv.getArgument(0);
            t.setId(1L);
            return t;
        });

        Training training = trainingService.createTraining(
                "Morning Cardio","Cardio", LocalDateTime.of(2025, 8, 17, 8,0,0), 30, trainerId, traineeId
        );

        assertEquals("Morning Cardio", training.getName());
        assertEquals("Cardio", training.getType());
        assertEquals(30, training.getDurationMinutes());
        assertEquals(trainerId, training.getTrainerId());
        assertEquals(traineeId, training.getTraineeId());
        assertNotNull(training.getId());

        verify(trainingDao).create(any(Training.class));
    }

    @Test
    void createTraining_shouldThrow_whenTrainerNotFound() {
        when(trainerDao.findById(1L)).thenReturn(Optional.empty());
        when(traineeDao.findById(2L)).thenReturn(Optional.of(new Trainee()));

        assertThrows(NoSuchElementException.class, () ->
                trainingService.createTraining("Test", "Type", LocalDateTime.now(), 30, 1L, 2L)
        );

        verify(trainingDao, never()).create(any());
    }

    @Test
    void createTraining_shouldThrow_whenTraineeNotFound() {
        when(trainerDao.findById(1L)).thenReturn(Optional.of(new Trainer()));
        when(traineeDao.findById(2L)).thenReturn(Optional.empty());

        assertThrows(NoSuchElementException.class, () ->
                trainingService.createTraining("Test", "Type", LocalDateTime.now(), 30, 1L, 2L)
        );

        verify(trainingDao, never()).create(any());
    }

    @Test
    void findTrainingById_ShouldReturnFromDao() {
        Training training = new Training();
        training.setId(1L);
        training.setName("Morning workout");

        when(trainingDao.findById(1L)).thenReturn(Optional.of(training));

        Optional<Training> result = trainingService.findById(1L);

        assertTrue(result.isPresent());
        assertEquals("Morning workout", result.get().getName());
    }

    @Test
    void listAll_ShouldReturnDaoList() {
        Training training = new Training();
        training.setId(1L);
        training.setName("Morning workout");
        training.setType("Strength");
        training.setDate(LocalDateTime.now());
        training.setDurationMinutes(60);
        training.setTrainerId(1L);
        training.setTraineeId(2L);

        when(trainingDao.listAll()).thenReturn(Collections.singletonList(training));

        List<Training> result = trainingService.listAll();

        assertEquals(1, result.size());
    }
}
