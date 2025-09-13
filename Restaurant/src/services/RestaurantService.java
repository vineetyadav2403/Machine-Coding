package services;

import entity.Restaurant;
import entity.Slots;

import java.time.LocalDate;
import java.time.LocalDateTime;

public interface RestaurantService {
    Restaurant getRestaurantById(String id);
    Boolean registerRestaurant(Restaurant restaurant);
    Boolean updateTimeSlot(String restaurantId, String userId, Slots slots, Integer tableNumber);
    Boolean bookTable(String userId, String passKey, String restaurantId, LocalDate date, LocalDateTime time,
                      Integer people, Integer tableNumber);
}
