package services.search;

import constants.SearchType;
import entity.Restaurant;
import entity.SearchRequest;

import java.util.List;

public class SearchByCost implements Search {
    @Override
    public List<Restaurant> search(SearchRequest request, List<Restaurant> restaurants) {
        return restaurants.stream()
                .filter(restaurant ->
                        restaurant.getCostForOne()*request.getNumberOfPeople() == request.getPrice())
                .toList();
    }

    @Override
    public SearchType getType() {
        return SearchType.COST;
    }
}
