package services;

import constants.Constants;
import entity.Calendar;
import entity.Order;
import entity.Restaurant;
import entity.Slots;
import repository.OrderRepository;
import repository.RestaurantRepository;
import repository.UserRepository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class RestaurantServiceImpl implements RestaurantService {

    public RestaurantServiceImpl() {

    }

    @Override
    public Restaurant getRestaurantById(String id) {
        return RestaurantRepository.getInstance().getRestaurantById(id);
    }

    @Override
    public Boolean registerRestaurant(Restaurant restaurant) {
        return RestaurantRepository.getInstance().registerRestaurant(restaurant);
    }

    @Override
    public Boolean updateTimeSlot(String restaurantId, String userId, Slots slots, Integer tableNumber) {
        Restaurant restaurant = RestaurantRepository.getInstance().getRestaurantById(restaurantId);

        if(!restaurant.getOwner().getUserId().equals(userId)) {
            throw new RuntimeException("User is not belong to this restaurant");
        }

        Calendar calendar = restaurant.getTableCalendarMap().getOrDefault(tableNumber, new Calendar());
        Map<LocalDate, List<Slots>> dateToSlot = calendar.getDateListMap();
        List<Slots> slots1 = dateToSlot.getOrDefault(slots.getDate(), new ArrayList<>());
        slots1.add(slots);
        dateToSlot.put(slots.getDate(), slots1);
        RestaurantRepository.getInstance().updateCalendar(calendar, restaurantId, tableNumber);
        return true;
    }

    @Override
    public Boolean bookTable(String userId, String passKey, String restaurantId, LocalDate date,
                             LocalDateTime time, Integer people, Integer tableNumber) {

        if(!UserRepository.getInstance().getUserById(userId).getPasskey().equals(passKey)) {
            throw new RuntimeException("Unauthorized request");
        }

        if(date.isBefore(LocalDate.now().plusDays(Constants.MAX_DAYS_ALLOWED))) {
            throw new RuntimeException("Not Available");
        }

        Calendar calendar = RestaurantRepository.getInstance().getRestaurantById(restaurantId).getTableCalendarMap()
                .get(tableNumber);

        if (!calendar.getDateListMap().containsKey(date)) {
            throw new RuntimeException("Wrong date");
        }

        RestaurantRepository.getInstance().getRestaurantById(restaurantId)
                .getTableCalendarMap().get(tableNumber).getDateListMap().get(date)
                .forEach(slot -> {
                    if(slot.getAvailable() && slot.getStartTime().equals(time)) {
                        slot.setBookedByUserId(userId);
                        slot.setAvailable(false);
                    }
                });

        OrderRepository.getInstance().order(new Order(userId, restaurantId, date, time, people));

        return false;
    }

}
