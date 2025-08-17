package org.example.services;

import org.gym.dao.TrainerDao;
import org.gym.entity.Trainer;
import org.gym.services.TrainerServiceImpl;
import org.gym.utility.UserCredentialsGenerator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import java.util.Collections;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class TrainerServiceImplTest {

    private TrainerDao trainerDao;
    private UserCredentialsGenerator credentialsGenerator;
    private TrainerServiceImpl trainerService;

    @BeforeEach
    void setUp(){
        trainerDao = mock(TrainerDao.class);
        credentialsGenerator = mock(UserCredentialsGenerator.class);
        trainerService = new TrainerServiceImpl();
        trainerService.setTrainerDao(trainerDao);
        trainerService.setCredentialsGenerator(credentialsGenerator);
    }

    @Test
    void createTrainer_shouldGenerateCredentials_andSave(){
        when(credentialsGenerator.generateUniqueUsername("Roman","Yensebayev")).thenReturn("roman.yensebayev");
        when(credentialsGenerator.generateRawPassword(anyInt())).thenReturn("secret1234");
        when(credentialsGenerator.encodePassword("secret1234")).thenReturn("HASHED");

        when(trainerDao.create(any())).thenAnswer(inv -> {
            Trainer t = inv.getArgument(0);
            t.setId(1L);
            return t;
        });

        ArgumentCaptor<Trainer> captor = ArgumentCaptor.forClass(Trainer.class);

        trainerService.createTrainer("Roman","Yensebayev", "Specialization");

        verify(trainerDao).create((captor.capture()));
        verify(credentialsGenerator).generateRawPassword(eq(10));

        Trainer saved = captor.getValue();
        assertEquals(1L, saved.getId());
        assertEquals("Roman", saved.getFirstName());
        assertEquals("Yensebayev", saved.getLastName());
        assertEquals("roman.yensebayev", saved.getUsername());
        assertEquals("HASHED", saved.getPassword());
    }

    @Test
    void updateTrainee_ShouldUpdateExisting() {
        Trainer trainer = new Trainer();
        trainer.setId(1L);
        trainer.setFirstName("Old");
        trainer.setLastName("Name");
        trainer.setSpecialization("Old specialization");

        when(trainerDao.findById(1L)).thenReturn(Optional.of(trainer));

        trainerService.updateTrainer(1L, "New", "Name","New specialization");

        assertEquals("New", trainer.getFirstName());
        assertEquals("New specialization", trainer.getSpecialization());
        verify(trainerDao).update(trainer);
    }

    @Test
    void updateTrainee_ShouldThrowIfNotFound() {
        when(trainerDao.findById(99L)).thenReturn(Optional.empty());

        assertThrows(NoSuchElementException.class, () ->
                trainerService.updateTrainer(99L, "X", "Y", "Spec")
        );
    }

    @Test
    void findTraineeById_ShouldReturnFromDao() {
        Trainer trainer = new Trainer();
        trainer.setId(1L);
        trainer.setFirstName("Roman");
        trainer.setLastName("Yensebayev");
        trainer.setSpecialization("Spec");

        when(trainerDao.findById(1L)).thenReturn(Optional.of(trainer));

        Optional<Trainer> result = trainerService.findTrainerById(1L);

        assertTrue(result.isPresent());
        assertEquals("Roman", result.get().getFirstName());
    }

    @Test
    void listAll_ShouldReturnDaoList() {
        Trainer trainer = new Trainer();
        trainer.setId(1L);
        trainer.setFirstName("Roman");
        trainer.setLastName("Yensebayev");
        trainer.setSpecialization("Spec");

        when(trainerDao.listAll()).thenReturn(Collections.singletonList(trainer));

        List<Trainer> result = trainerService.listAll();

        assertEquals(1, result.size());
    }
}
