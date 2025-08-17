package org.example.services;

import org.gym.dao.TraineeDao;
import org.gym.entity.Trainee;
import org.gym.services.TraineeServiceImpl;
import org.gym.utility.UserCredentialsGenerator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import java.time.LocalDate;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class TraineeServiceImplTest {
    private TraineeDao traineeDao;
    private UserCredentialsGenerator credentialsGenerator;
    private TraineeServiceImpl traineeService;

    @BeforeEach
    void setUp(){
        traineeDao = mock(TraineeDao.class);
        credentialsGenerator = mock(UserCredentialsGenerator.class);
        traineeService = new TraineeServiceImpl();
        traineeService.setTrainerDao(traineeDao);
        traineeService.setCredentialsGenerator(credentialsGenerator);
    }

    @Test
    void createTrainee_shouldGenerateCredentials_andSave(){
        when(credentialsGenerator.generateUniqueUsername("Roman","Yensebayev")).thenReturn("roman.yensebayev");
        when(credentialsGenerator.generateRawPassword(anyInt())).thenReturn("secret1234");
        when(credentialsGenerator.encodePassword("secret1234")).thenReturn("HASHED");

        when(traineeDao.create(any())).thenAnswer(inv -> {
            Trainee t = inv.getArgument(0);
            t.setId(1L);
            return t;
        });

        ArgumentCaptor<Trainee> captor = ArgumentCaptor.forClass(Trainee.class);

        traineeService.createTrainee("Roman","Yensebayev", LocalDate.of(1999,5,10),"Street 1");

        verify(traineeDao).create((captor.capture()));
        verify(credentialsGenerator).generateRawPassword(eq(10));

        Trainee saved = captor.getValue();
        assertEquals(1L, saved.getId());
        assertEquals("Roman", saved.getFirstName());
        assertEquals("Yensebayev", saved.getLastName());
        assertEquals("roman.yensebayev", saved.getUsername());
        assertEquals("HASHED", saved.getPassword());
    }

    @Test
    void updateTrainee_ShouldUpdateExisting() {
        Trainee trainee = new Trainee();
        trainee.setId(1L);
        trainee.setFirstName("Old");
        trainee.setLastName("Name");
        trainee.setDateOfBirth(LocalDate.of(1990, 1, 1));
        trainee.setAddress("Old address");

        when(traineeDao.findById(1L)).thenReturn(Optional.of(trainee));

        traineeService.updateTrainee(1L, "New", "Name", LocalDate.of(2000, 2, 2), "New address");

        assertEquals("New", trainee.getFirstName());
        assertEquals(LocalDate.of(2000, 2, 2), trainee.getDateOfBirth());
        assertEquals("New address", trainee.getAddress());
        verify(traineeDao).update(trainee);
    }

    @Test
    void updateTrainee_ShouldThrowIfNotFound() {
        when(traineeDao.findById(99L)).thenReturn(Optional.empty());

        assertThrows(NoSuchElementException.class, () ->
                traineeService.updateTrainee(99L, "X", "Y", LocalDate.now(), "Addr")
        );
    }

    @Test
    void deleteTrainee_ShouldCallDaoDelete() {
        Trainee trainee = new Trainee();
        trainee.setId(1L);
        trainee.setFirstName("Roman");
        trainee.setLastName("Yensebayev");
        trainee.setDateOfBirth(LocalDate.of(1999, 5, 10));
        trainee.setAddress("Street 1");

        traineeService.deleteTrainee(trainee);

        verify(traineeDao).delete(1L);
    }

    @Test
    void findTraineeById_ShouldReturnFromDao() {
        Trainee trainee = new Trainee();
        trainee.setId(1L);
        trainee.setFirstName("Roman");
        trainee.setLastName("Yensebayev");
        trainee.setDateOfBirth(LocalDate.of(1999, 5, 10));
        trainee.setAddress("Street 1");

        when(traineeDao.findById(1L)).thenReturn(Optional.of(trainee));

        Optional<Trainee> result = traineeService.findTraineeById(1L);

        assertTrue(result.isPresent());
        assertEquals("Roman", result.get().getFirstName());
    }

    @Test
    void listAll_ShouldReturnDaoList() {
        Trainee trainee = new Trainee();
        trainee.setId(1L);
        trainee.setFirstName("Roman");
        trainee.setLastName("Yensebayev");
        trainee.setDateOfBirth(LocalDate.of(1999, 5, 10));
        trainee.setAddress("Street 1");

        when(traineeDao.listAll()).thenReturn(Collections.singletonList(trainee));

        List<Trainee> result = traineeService.listAll();

        assertEquals(1, result.size());
    }

}
