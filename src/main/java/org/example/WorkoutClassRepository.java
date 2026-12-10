package org.example;


import jakarta.persistence.PersistenceConfiguration;

public class WorkoutClassRepository {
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
    }
}
