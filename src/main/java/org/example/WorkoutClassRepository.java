package org.example;


import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;

import java.time.DayOfWeek;
import java.util.List;

public class WorkoutClassRepository {

    private final EntityManagerFactory emf;

    public WorkoutClassRepository(EntityManagerFactory emf) {
        this.emf = emf;
    }

    public WorkoutClass create(WorkoutClassInfo input) {
        try (EntityManager em = emf.createEntityManager()) {
            var tx = em.getTransaction();
            try {
                tx.begin();

                Instructor instructor = em.getReference(Instructor.class, input.instructorId());
                WorkoutClass wc = new WorkoutClass();

                wc.setName(input.name());
                wc.setWeekday(input.weekday());
                wc.setStartTime(input.startTime());
                wc.setMaxSpots(input.maxSpots());
                wc.setInstructor(instructor);
                em.persist(wc);

                tx.commit();

                em.refresh(wc);

                return wc;
            } catch (Exception e) {
                if (tx.isActive())
                    tx.rollback();
                throw e;
            }
        }
    }

    public WorkoutClass findById(int id) {
        try (EntityManager em = emf.createEntityManager()) {
            var tx = em.getTransaction();
            try {
                tx.begin();

                WorkoutClass wc = em.createQuery(
                                "SELECT wc FROM WorkoutClass wc WHERE wc.id = :id",
                                WorkoutClass.class
                        )
                        .setParameter("id", id)
                        .getSingleResult();

                tx.commit();


                return wc;
            } catch (Exception e) {
                if (tx.isActive())
                    tx.rollback();
                throw e;
            }
        }
    }
    public List<WorkoutClass> findAll() {
        try (EntityManager em = emf.createEntityManager()) {
            var tx = em.getTransaction();
            try {
                tx.begin();

                List<WorkoutClass> wc = em.createQuery("SELECT wc FROM WorkoutClass wc ").getResultList();


                tx.commit();


                return wc;
            } catch (Exception e) {
                if (tx.isActive())
                    tx.rollback();
                throw e;
            }
        }
    }
    public WorkoutClass update(int id, WorkoutClassInfo input) {
        try (EntityManager em = emf.createEntityManager()) {
            EntityTransaction tx = em.getTransaction();
            try {
                tx.begin();


                WorkoutClass wc = em.find(WorkoutClass.class, id);
                if (wc == null) {
                    throw new IllegalArgumentException("Inget pass hittades med id: " + id);
                }


                Instructor instructor = em.getReference(Instructor.class, input.instructorId());
                wc.setName(input.name());
                wc.setWeekday(input.weekday());
                wc.setStartTime(input.startTime());
                wc.setMaxSpots(input.maxSpots());
                wc.setInstructor(instructor);


                tx.commit();
                em.refresh(wc);
                return wc;
            } catch (Exception e) {
                if (tx.isActive()) tx.rollback();
                throw e;
            }
        }
    }
    public boolean delete(int id) {
        try (EntityManager em = emf.createEntityManager()) {
            EntityTransaction tx = em.getTransaction();
            try {
                tx.begin();

                WorkoutClass wc = em.find(WorkoutClass.class, id);
                if (wc == null) {
                    tx.rollback();
                    return false;
                }

                em.remove(wc);
                tx.commit();
                return true;
            } catch (Exception e) {
                if (tx.isActive()) tx.rollback();
                throw e;
            }
        }

    }
    public List<WorkoutClass> findByWeekday(DayOfWeek weekday) {
        try (EntityManager em = emf.createEntityManager()) {
            EntityTransaction tx = em.getTransaction();
            try {
                tx.begin();

                List<WorkoutClass> wc = em.createQuery(
                                "SELECT wc FROM WorkoutClass wc WHERE wc.weekday = :weekday ORDER BY wc.startTime",
                                WorkoutClass.class
                        )
                        .setParameter("weekday", weekday)
                        .getResultList();

                tx.commit();
                return wc;
            } catch (Exception e) {
                if (tx.isActive()) tx.rollback();
                throw e;
            }


        }
    }
}