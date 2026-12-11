package org.example;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.PersistenceConfiguration;

import java.time.DayOfWeek;
import java.time.LocalTime;
import java.util.List;

public class Main {
    static void main() {
        PersistenceConfiguration config = new PersistenceConfiguration("mysql")
                .managedClass(WorkoutClass.class)
                .managedClass(Instructor.class)
                .property("hibernate.show_sql", "true")
                .property("hibernate.format_sql", "true")
                .property("hibernate.highlight_sql","true")
                .property("jakarta.persistence.jdbc.url", System.getenv("MYSQL_URL"))
                .property("jakarta.persistence.jdbc.user", System.getenv("MYSQL_USER"))
                .property("jakarta.persistence.jdbc.password", System.getenv("MYSQL_PASS"));

        try (EntityManagerFactory emf = Persistence.createEntityManagerFactory(config)){

            WorkoutClassRepository repo = new WorkoutClassRepository(emf);
            //create
            WorkoutClass newWorkOutCLass = repo.create(new WorkoutClassInfo
                    ("Yoga", DayOfWeek.MONDAY, LocalTime.of(11,00,00), 40,1));

            print(newWorkOutCLass);
            //findById
            print(repo.findById(4));
            //findALL
            printList(repo.findAll());
            //update
            print(repo.update(4,new WorkoutClassInfo
                    ("Spinning", DayOfWeek.TUESDAY, LocalTime.of(12,30,00), 30,2)));
            //delete
            int idnr = 2;
            IO.println("Borttagning av träningspass " + idnr + " lyckades: " + (repo.delete( idnr) ? "JA" : "NEJ"));
            // findByWeekday
            IO.println("\nPass på tisdagar:");
            printList(repo.findByWeekday(DayOfWeek.TUESDAY));
            //print too se the possible changes.
            printList(repo.findAll());

        }catch (Exception e) {
            e.printStackTrace();
        }

    }

    public static void print(WorkoutClass wc) {
        printHeader();
        System.out.printf("%-4d | %-22s | %-10s | %-8s | %2d platser | %s%n",
                wc.getId(),
                wc.getName(),
                wc.getWeekday(),
                wc.getStartTime(),
                wc.getMaxSpots(),
                wc.getInstructor().getId()
        );
    }
    public static void printList(List<WorkoutClass> list) {
        printHeader();

        for (WorkoutClass wc : list) {
            System.out.printf("%-4d | %-22s | %-10s | %-8s | %2d platser | %s%n",
                    wc.getId(),
                    wc.getName(),
                    wc.getWeekday(),
                    wc.getStartTime(),
                    wc.getMaxSpots(),
                    wc.getInstructor() != null ? wc.getInstructor().getId() : "-"
            );
        }
    }
    public static void printHeader() {
        System.out.printf("%-4s | %-22s | %-10s | %-8s | %-10s | %s%n",
                "ID", "Pass", "Dag", "Tid", "Platser", "Instruktör"
        );
        System.out.println("-".repeat(72));
    }

}
