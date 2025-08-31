package modules.doctor.entity;

import java.time.LocalTime;

public class Schedule {
    private LocalTime startTime;
    private LocalTime endTime;

    public Schedule(LocalTime startTime, LocalTime endTime) {
        this.startTime = startTime;
        this.endTime = endTime;
    }

    // Getters
    public LocalTime getStartTime() {
        return startTime;
    }

    public LocalTime getEndTime() {
        return endTime;
    }

    // Setters
    public void setStartTime(LocalTime startTime) {
        this.startTime = startTime;
    }

    public void setEndTime(LocalTime endTime) {
        this.endTime = endTime;
    }

    public String toString() {
        return "startTime: " + startTime + " | endTime: " + endTime;
    }
}
