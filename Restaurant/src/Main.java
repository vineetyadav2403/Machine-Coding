import constants.FoodType;
import constants.SearchType;
import constants.UserType;
import entity.*;
import factory.SearchFactory;
import services.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        UserService userService = new UserServiceImpl();
        RestaurantService restaurantService = new RestaurantServiceImpl();
        new SearchFactory();
        SearchService searchService = new SearchServiceImpl();

        //Resister User
        userService.registerUserId(new User("1", "Vineet", UserType.NORMAL, "123"));
        userService.registerUserId(new User("2", "Manish", UserType.NORMAL, "124"));
        userService.registerUserId(new User("3", "Dharm", UserType.NORMAL, "125"));
        userService.registerUserId(new User("4", "Apurva", UserType.NORMAL, "126"));

        //Resister Restaurant Owner
        userService.registerUserId(new User("5", "PQR", UserType.RESTAURANT_OWNER, "123"));
        userService.registerUserId(new User("6", "XYZ", UserType.RESTAURANT_OWNER, "128"));
        userService.registerUserId(new User("7", "ABC", UserType.RESTAURANT_OWNER, "127"));

        for (int i = 1; i < 8; i++) {
            System.out.println(userService.getUserById(String.valueOf(i)));
        }

        restaurantService.registerRestaurant(new Restaurant("1",
                userService.getUserById("5"), "BLR CAFE", "Bangalore", "HSR",
                new Cuisine("Rice", 10.2, FoodType.VEG), new HashMap<>(),20));

        restaurantService.registerRestaurant(new Restaurant("2",
                userService.getUserById("6"), "Udupi", "Bangalore", "HSR",
                new Cuisine("Chicken", 10.2, FoodType.NON_VEG), new HashMap<>(), 10));

        restaurantService.updateTimeSlot("1", "5", new Slots(LocalDate.of(2025, 10, 13),
                LocalDateTime.of(2025, 10, 13, 12, 0), true, null), 1);
        restaurantService.updateTimeSlot("1", "5", new Slots(LocalDate.of(2025, 10, 13),
                LocalDateTime.of(2025, 10, 13, 13, 0), true, null), 2);

        restaurantService.bookTable("1", "123", "1", LocalDate.of(2025, 10, 13),
                LocalDateTime.of(2025, 10, 13, 12, 0), 10, 1);

        restaurantService.bookTable("2", "124", "1", LocalDate.of(2025, 10, 13),
                LocalDateTime.of(2025, 10, 13, 12, 0), 10, 1);

        for (int i = 1; i < 3; i++) {
            System.out.println(restaurantService.getRestaurantById(String.valueOf(i)));
        }

        List<Restaurant> restaurants = searchService
                .search(List.of(new SearchRequest(SearchType.CITY, "Bangalore", null, null),
                        new SearchRequest(SearchType.RESTAURANT_NAME, "Udupi", null, null)));

        System.out.println(restaurants);

        System.out.println();
    }
}
