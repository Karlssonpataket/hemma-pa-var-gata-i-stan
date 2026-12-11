package org.example;


import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;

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
                if (!tx.isActive())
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
                if (!tx.isActive())
                    tx.rollback();
                throw e;
            }
        }
    }
}