package entity;

import constants.SearchType;

public class SearchRequest {
    private SearchType searchType;
    private String value;
    private Integer numberOfPeople;
    private Integer price;

    public SearchRequest(SearchType searchType, String value, Integer numberOfPeople, Integer price) {
        this.searchType = searchType;
        this.value = value;
        this.numberOfPeople = numberOfPeople;
        this.price = price;
    }

    public SearchRequest() {
    }

    @Override
    public String toString() {
        return "SearchRequest{" +
                "searchType=" + searchType +
                ", value='" + value + '\'' +
                ", numberOfPeople=" + numberOfPeople +
                ", price=" + price +
                '}';
    }

    public SearchType getSearchType() {
        return searchType;
    }

    public void setSearchType(SearchType searchType) {
        this.searchType = searchType;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    public Integer getNumberOfPeople() {
        return numberOfPeople;
    }

    public void setNumberOfPeople(Integer numberOfPeople) {
        this.numberOfPeople = numberOfPeople;
    }

    public Integer getPrice() {
        return price;
    }

    public void setPrice(Integer price) {
        this.price = price;
    }
}
