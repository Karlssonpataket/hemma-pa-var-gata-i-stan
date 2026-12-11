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