package services;

import entity.Restaurant;
import entity.SearchRequest;
import factory.SearchFactory;
import repository.RestaurantRepository;
import services.search.Search;

import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

public class SearchServiceImpl implements SearchService {
    @Override
    public List<Restaurant> search(List<SearchRequest> searchRequests) {
        AtomicReference<List<Restaurant>> restaurants = new AtomicReference<>(RestaurantRepository.getInstance().getAll());
        searchRequests.forEach(search -> {
            Search search1 = SearchFactory.searchTypeSearchMap.get(search.getSearchType());
            restaurants.set(search1.search(search, restaurants.get()));
        });
        return restaurants.get();
    }
}
