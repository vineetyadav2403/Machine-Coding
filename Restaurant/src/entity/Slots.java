package entity;

import constants.Constants;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class Slots {
    private LocalDate date;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private Boolean isAvailable;
    private String bookedByUserId;

    public Slots(LocalDate date, LocalDateTime startTime, Boolean isAvailable, String bookedByUserId) {
        this.date = date;
        this.startTime = startTime;
        this.endTime = startTime.plusHours(Constants.SLOT_DURATION);
        this.isAvailable = isAvailable;
        this.bookedByUserId = bookedByUserId;
    }

    @Override
    public String toString() {
        return "Slots{" +
                "date=" + date +
                ", startTime=" + startTime +
                ", endTime=" + endTime +
                ", isAvailable=" + isAvailable +
                ", bookedByUserId='" + bookedByUserId + '\'' +
                '}';
    }

    public Slots() {
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalDateTime startTime) {
        this.startTime = startTime;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }

    public void setEndTime(LocalDateTime endTime) {
        this.endTime = endTime;
    }

    public Boolean getAvailable() {
        return isAvailable;
    }

    public void setAvailable(Boolean available) {
        isAvailable = available;
    }

    public String getBookedByUserId() {
        return bookedByUserId;
    }

    public void setBookedByUserId(String bookedByUserId) {
        this.bookedByUserId = bookedByUserId;
    }
}
