package org.example.dao;

import org.gym.dao.TraineeDaoImpl;
import org.gym.entity.Trainee;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

public class TraineeDaoImplTest {

    private TraineeDaoImpl traineeDao;

    @BeforeEach
    void setUp() {
        traineeDao = new TraineeDaoImpl();
        traineeDao.setStorage(new HashMap<>());
    }

    @Test
    void create_shouldAssignIdAndSave() {
        Trainee trainee = new Trainee();
        trainee.setFirstName("John");
        trainee.setUsername("john123");

        Trainee saved = traineeDao.create(trainee);

        assertNotNull(saved.getId());
        assertEquals("John", saved.getFirstName());
        assertEquals("john123", saved.getUsername());
        assertTrue(traineeDao.findById(saved.getId()).isPresent());
    }

    @Test
    void update_shouldReplaceExistingTrainee() {
        Trainee trainee = new Trainee();
        trainee.setUsername("jane123");
        trainee = traineeDao.create(trainee);

        trainee.setFirstName("Jane Updated");
        Trainee updated = traineeDao.update(trainee);

        assertEquals("Jane Updated", updated.getFirstName());
        assertEquals(updated, traineeDao.findById(updated.getId()).get());
    }

    @Test
    void update_shouldThrow_whenTraineeNotFound() {
        Trainee trainee = new Trainee();
        trainee.setId(999L);
        trainee.setUsername("ghost");

        assertThrows(NoSuchElementException.class, () -> traineeDao.update(trainee));
    }

    @Test
    void findByUsername_shouldReturnTrainee_whenExists() {
        Trainee trainee = new Trainee();
        trainee.setUsername("uniqueUser");
        traineeDao.create(trainee);

        Optional<Trainee> found = traineeDao.findByUsername("uniqueUser");

        assertTrue(found.isPresent());
        assertEquals("uniqueUser", found.get().getUsername());
    }

    @Test
    void findByUsername_shouldReturnEmpty_whenNotExists() {
        assertTrue(traineeDao.findByUsername("doesNotExist").isEmpty());
    }

    @Test
    void listAll_shouldReturnAllTrainees() {
        Trainee trainee1 = new Trainee();
        trainee1.setFirstName("Alice");
        trainee1.setLastName("Smith");
        trainee1.setDateOfBirth(LocalDate.of(2000, 1, 1));
        trainee1.setAddress("address1");
        trainee1.setUsername("alice");
        trainee1.setPassword("pass");

        traineeDao.create(trainee1);

        Trainee trainee2 = new Trainee();
        trainee2.setFirstName("Bob");
        trainee2.setLastName("Brown");
        trainee2.setDateOfBirth(LocalDate.of(1995, 5, 5));
        trainee2.setAddress("address2");
        trainee2.setUsername("bob");
        trainee2.setPassword("pass");

        traineeDao.create(trainee2);

        List<Trainee> trainees = traineeDao.listAll();

        assertEquals(2, trainees.size());
    }

    @Test
    void listAll_shouldReturnCopyNotLiveReference() {
        Trainee trainee = new Trainee();
        trainee.setUsername("copyTest");
        traineeDao.create(trainee);

        List<Trainee> list1 = traineeDao.listAll();
        List<Trainee> list2 = traineeDao.listAll();

        assertEquals(list1, list2);

        assertNotSame(list1, list2);

        list1.clear();
        assertEquals(1, traineeDao.listAll().size());
    }

    @Test
    void delete_shouldRemoveTrainee() {
        Trainee trainee = new Trainee();
        traineeDao.create(trainee);

        traineeDao.delete(trainee.getId());

        assertTrue(traineeDao.findById(trainee.getId()).isEmpty());
    }

    @Test
    void setInitialId_shouldAffectNextGeneratedId() {
        traineeDao.setInitialId(100);

        Trainee trainee = new Trainee();
        traineeDao.create(trainee);

        assertEquals(101L, trainee.getId());
    }
}
