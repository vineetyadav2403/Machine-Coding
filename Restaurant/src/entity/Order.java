package entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class Order {
    private String userId;
    private String restaurantId;
    private LocalDate bookingDate;
    private LocalDateTime time;
    private Integer people;

    public Order(String userId, String restaurantId, LocalDate bookingDate, LocalDateTime time, Integer people) {
        this.userId = userId;
        this.restaurantId = restaurantId;
        this.bookingDate = bookingDate;
        this.time = time;
        this.people = people;
    }

    public Order() {
    }

    @Override
    public String toString() {
        return "Order{" +
                "userId='" + userId + '\'' +
                ", restaurantId='" + restaurantId + '\'' +
                ", bookingDate=" + bookingDate +
                ", time=" + time +
                ", people=" + people +
                '}';
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getRestaurantId() {
        return restaurantId;
    }

    public void setRestaurantId(String restaurantId) {
        this.restaurantId = restaurantId;
    }

    public LocalDate getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(LocalDate bookingDate) {
        this.bookingDate = bookingDate;
    }

    public LocalDateTime getTime() {
        return time;
    }

    public void setTime(LocalDateTime time) {
        this.time = time;
    }

    public Integer getPeople() {
        return people;
    }

    public void setPeople(Integer people) {
        this.people = people;
    }
}

