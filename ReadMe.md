# Inlämningsuppgift 3 utveckling mot databaser
### 1.
drop database if exists gymdb;
create database gymdb;
use gymdb;

create table instructor(
id smallint primary key auto_increment,
name varchar(255),
phone varchar(15) unique
);

create table workout_class(
id smallint primary key auto_increment,
name varchar(255),
weekday enum('MONDAY','TUESDAY','WEDNESDAY','THURSDAY','FRIDAY','SATURDAY','SUNDAY'),
start_time time not null ,
max_spots smallint check(max_spots>0 & max_spots<50),
instructor_id smallint,
foreign key (instructor_id) references instructor(id)

);

### 2.
insert ignore into instructor (name,phone) values
('Jonatan Svensson','0707112233'),
('Mia Jansson', '0707122334');

truncate table workout_class;
replace into workout_class (name, weekday, start_time, max_spots, instructor_id) values
('svettas till döds', 'TUESDAY','09:30:00',30,1),
('Cross Fit extreme','TUESDAY','06:00:00',49,1),
('Hoppgympa', 'WEDNESDAY','19:00:00',40,1),
('Styrkepass','Thursday','18:30:00',20,1);


### 3.
sql fråga 1:
select * from workout_class where weekday='TUESDAY' ORDER BY start_time;

sql svar1:
2,Cross Fit extreme,TUESDAY,06:00:00,49,1
1,svettas till döds,TUESDAY,09:30:00,30,1

sql fråga2:
select workout_class.id,workout_class.name,workout_class.weekday,workout_class.start_time, instructor.name
from workout_class join instructor where instructor.instructor_id = workout_class.instructor_id;

sql svar 3:
1,svettas till döds,TUESDAY,09:30:00,Jonatan Svensson
2,Cross Fit extreme,TUESDAY,06:00:00,Jonatan Svensson
3,Hoppgympa,WEDNESDAY,19:00:00,Jonatan Svensson
4,Strykepass,THURSDAY,18:30:00,Jonatan Svensson

sql fråga3:
select instructor.name,count(instructor_id)from workout_class as antal_pass_per_instruktör
join instructor where instructor.id = instructor_id group by instructor.name;

sql svar3:
Jonatan Svensson,4

sql fråga 4:
select instructor.id, instructor.name from instructor left join workout_class ON instructor.id = workout_class.instructor_id
where workout_class.id is null;

sql svar 4:
2,Mia Jansson

### 4.5.6.

gjorda i koden.

### 7.
## sql kod:

drop database if exists gymdb;
create database gymdb;
use gymdb;

create table instructor(
id smallint primary key auto_increment,
name varchar(255),
phone varchar(15) unique
);

create table workout_class(
id smallint primary key auto_increment,
name varchar(255),
weekday enum('MONDAY','TUESDAY','WEDNESDAY','THURSDAY','FRIDAY','SATURDAY','SUNDAY'),
start_time time not null ,
max_spots smallint check(max_spots>0 & max_spots<50),
instructor_id smallint,
foreign key (instructor_id) references instructor(id)

);
insert ignore into instructor (name,phone) values
('Jonatan Svensson','0707112233'),
('Mia Jansson', '0707122334');

truncate table workout_class;
replace into workout_class (name, weekday, start_time, max_spots, instructor_id) values
('svettas till döds', 'TUESDAY','09:30:00',30,1),
('Cross Fit extreme','TUESDAY','06:00:00',49,1),
('Hoppgympa', 'WEDNESDAY','19:00:00',40,1),
('Styrkepass','Thursday','18:30:00',20,1);

select * from workout_class where weekday='TUESDAY' ORDER BY start_time;

select workout_class.id,workout_class.name,workout_class.weekday,workout_class.start_time, instructor.name
from workout_class join instructor where instructor.id = workout_class.instructor_id;

select instructor.name,count(instructor_id)from workout_class as antal_pass_per_instruktör
join instructor where instructor.id = instructor_id group by instructor.name;

select instructor.id, instructor.name from instructor left join workout_class ON instructor.id = workout_class.instructor_id
where workout_class.id is null;

## Javakod :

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
package org.example;

import java.time.DayOfWeek;
import java.time.LocalTime;

public record WorkoutClassInfo(
String name,
DayOfWeek weekday,
LocalTime startTime,
Integer maxSpots,
int instructorId
) {
public WorkoutClassInfo {
if (name == null || name.isBlank()) {
throw new IllegalArgumentException("Passet måste ha ett namn");
}
if (weekday == null) {
throw new IllegalArgumentException("Veckodag måste anges");
}
if (startTime == null) {
throw new IllegalArgumentException("Starttid måste anges");
}
if (maxSpots <= 0 || maxSpots >= 50) {
throw new IllegalArgumentException("Antal platser måste vara mellan 1 och 49");
}
if (instructorId <= 0) {
throw new IllegalArgumentException("Ogiltigt instruktörs-ID");
}
}


}
package org.example;

import jakarta.persistence.*;

import java.time.DayOfWeek;
import java.time.LocalTime;

@Entity
@Table(name = "workout_class", schema = "gymdb")
public class WorkoutClass {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
@Column(name = "id", nullable = false)
private Short id;

    @Column(name = "name")
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(name = "weekday")
    private DayOfWeek weekday;

    @Column(name = "start_time", nullable = false)
    private LocalTime startTime;

    @Column(name = "max_spots")
    private Integer maxSpots;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "instructor_id")
    private Instructor instructor;

    public Short getId() {
        return id;
    }

    public void setId(Short id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public DayOfWeek getWeekday() {
        return weekday;
    }

    public void setWeekday(DayOfWeek weekday) {
        this.weekday = weekday;
    }

    public LocalTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalTime startTime) {
        this.startTime = startTime;
    }

    public Integer getMaxSpots() {
        return maxSpots;
    }

    public void setMaxSpots(Integer maxSpots) {
        this.maxSpots = maxSpots;
    }

    public Instructor getInstructor() {
        return instructor;
    }

    public void setInstructor(Instructor instructor) {
        this.instructor = instructor;
    }

}
package org.example;

import jakarta.persistence.*;

import java.util.LinkedHashSet;
import java.util.Set;

@Entity
@Table(name = "instructor", schema = "gymdb")
public class Instructor {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
@Column(name = "id", nullable = false)
private Short id;

    @Column(name = "name")
    private String name;

    @Column(name = "phone", length = 15)
    private String phone;

    @OneToMany(mappedBy = "instructor")
    private Set<WorkoutClass> workoutClasses = new LinkedHashSet<>();

    public Short getId() {
        return id;
    }

    public void setId(Short id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public Set<WorkoutClass> getWorkoutClasses() {
        return workoutClasses;
    }

    public void setWorkoutClasses(Set<WorkoutClass> workoutClasses) {
        this.workoutClasses = workoutClasses;
    }

}
