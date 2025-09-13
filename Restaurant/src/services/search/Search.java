package services.search;

import constants.SearchType;
import entity.Restaurant;
import entity.SearchRequest;

import java.util.List;

public interface Search {
    List<Restaurant> search(SearchRequest request, List<Restaurant> restaurants);
    SearchType getType();
}
