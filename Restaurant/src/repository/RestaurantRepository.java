package repository;

import entity.Calendar;
import entity.Restaurant;
import exception.InvalidUserException;
import exception.UserNotFoundException;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public class RestaurantRepository {
    private static volatile RestaurantRepository instance;

    private RestaurantRepository() {}

    public static RestaurantRepository getInstance() {
        if (instance == null) {
            synchronized (RestaurantRepository.class) {
                if (instance == null) {
                    instance = new RestaurantRepository();
                }
            }
        }
        return instance;
    }

    private final Map<String, Restaurant> restaurantMap = new HashMap<>();

    public Restaurant getRestaurantById(String id) {
        if(restaurantMap.containsKey(id)) return restaurantMap.get(id);
        else throw new UserNotFoundException("Restaurant is not found for id : " + id);
    }

    public List<Restaurant> getAll() {
        return restaurantMap.values().stream().toList();
    }

    public synchronized Boolean registerRestaurant(Restaurant restaurant) {
        if(Objects.isNull(restaurant))
            throw new InvalidUserException("Restaurant should not be null");
        if(restaurantMap.containsKey(restaurant.getId())) {
            throw new InvalidUserException("Restaurant is already exists in the system");
        }

        restaurantMap.put(restaurant.getId(), restaurant);
        return true;
    }

    public synchronized Boolean updateCalendar(Calendar calendar, String restaurantId, Integer tableNumber) {
        Restaurant restaurant = restaurantMap.get(restaurantId);
        Map<Integer, Calendar> calendarMap = restaurant.getTableCalendarMap();
        calendarMap.put(tableNumber, calendar);
        restaurant.setTableCalendarMap(calendarMap);
        restaurantMap.put(restaurantId, restaurant);
        return true;
    }
}
