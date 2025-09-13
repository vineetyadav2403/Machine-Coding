package factory;

import constants.SearchType;
import services.search.*;

import java.util.HashMap;
import java.util.Map;

public class SearchFactory {
    public static Map<SearchType, Search> searchTypeSearchMap = new HashMap<>();

    public SearchFactory() {
        init();
    }
    public void init() {
        searchTypeSearchMap.put(SearchType.AREA, new SearchByArea());
        searchTypeSearchMap.put(SearchType.CITY, new SearchByCity());
        searchTypeSearchMap.put(SearchType.COST, new SearchByCost());
        searchTypeSearchMap.put(SearchType.CUISINE, new SearchByCuisine());
        searchTypeSearchMap.put(SearchType.FOOT_TYPE, new SearchByFoodType());
        searchTypeSearchMap.put(SearchType.RESTAURANT_NAME, new SearchByRestaurantName());
    }
}
