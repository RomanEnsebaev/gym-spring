package org.example.dao;

import org.gym.dao.TrainerDao;
import org.gym.dao.TrainerDaoImpl;
import org.gym.entity.Trainee;
import org.gym.entity.Trainer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

public class TrainerDaoImplTest {
    private TrainerDaoImpl trainerDao;

    @BeforeEach
    void setUp(){
        trainerDao = new TrainerDaoImpl();
        trainerDao.setStorage(new HashMap<>());
    }

    @Test
    void create_shouldAssignIdAndSave() {
        Trainer trainer = new Trainer();
        trainer.setUsername("coach1");

        Trainer saved = trainerDao.create(trainer);

        assertNotNull(saved.getId());
        assertEquals("coach1", saved.getUsername());
        assertTrue(trainerDao.findById(saved.getId()).isPresent());
    }

    @Test
    void update_shouldReplaceExistingTrainer() {
        Trainer trainer = new Trainer();
        trainer.setUsername("coachX");
        trainer = trainerDao.create(trainer);

        trainer.setFirstName("UpdatedName");
        Trainer updated = trainerDao.update(trainer);

        assertEquals("UpdatedName", updated.getFirstName());
        assertEquals(updated, trainerDao.findById(updated.getId()).get());
    }

    @Test
    void update_shouldThrow_whenTrainerNotFound() {
        Trainer trainer = new Trainer();
        trainer.setId(999L);
        trainer.setUsername("ghost");

        assertThrows(NoSuchElementException.class, () -> trainerDao.update(trainer));
    }

    @Test
    void findByUsername_shouldReturnTrainer_whenExists() {
        Trainer trainer = new Trainer();
        trainer.setUsername("uniqueCoach");
        trainerDao.create(trainer);

        Optional<Trainer> found = trainerDao.findByUsername("uniqueCoach");

        assertTrue(found.isPresent());
        assertEquals("uniqueCoach", found.get().getUsername());
    }

    @Test
    void findByUsername_shouldReturnEmpty_whenNotExists() {
        assertTrue(trainerDao.findByUsername("doesNotExist").isEmpty());
    }

    @Test
    void listAll_shouldReturnAllTrainers() {
        Trainer trainer1 = new Trainer();
        trainer1.setFirstName("Alice");
        trainer1.setLastName("Smith");

        trainerDao.create(trainer1);

        Trainer trainer2 = new Trainer();
        trainer2.setFirstName("Bruce");
        trainer2.setLastName("Lee");

        trainerDao.create(trainer2);

        List<Trainer> trainers = trainerDao.listAll();

        assertEquals(2, trainers.size());
    }

    @Test
    void listAll_shouldReturnCopyNotLiveReference() {
        Trainer trainer = new Trainer();
        trainer.setFirstName("Copy");
        trainer.setLastName("Test");
        trainerDao.create(trainer);

        List<Trainer> list1 = trainerDao.listAll();
        List<Trainer> list2 = trainerDao.listAll();

        assertEquals(list1, list2);
        assertNotSame(list1, list2);

        list1.clear();
        assertEquals(1, trainerDao.listAll().size());
    }

    @Test
    void setInitialId_shouldAffectNextGeneratedId() {
        trainerDao.setInitialId(200);

        Trainer trainer = new Trainer();
        trainerDao.create(trainer);

        assertEquals(201L, trainer.getId());
    }
}
