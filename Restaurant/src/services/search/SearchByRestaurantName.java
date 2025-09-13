package services.search;

import constants.SearchType;
import entity.Restaurant;
import entity.SearchRequest;

import java.util.List;

public class SearchByRestaurantName implements Search {
    @Override
    public List<Restaurant> search(SearchRequest request, List<Restaurant> restaurants) {
        return restaurants.stream()
                .filter(restaurant -> restaurant.getName().equals(request.getValue()))
                .toList();
    }

    @Override
    public SearchType getType() {
        return SearchType.RESTAURANT_NAME;
    }
}
