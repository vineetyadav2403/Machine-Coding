package services;

import entity.Restaurant;
import entity.SearchRequest;

import java.util.List;

public interface SearchService {

    List<Restaurant> search(List<SearchRequest> searchRequests);

}
