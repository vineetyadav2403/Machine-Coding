package entity;

import java.util.Map;

public class Restaurant {
    private String id;
    private User owner;
    private String name;
    private String city;
    private String area;
    private Cuisine cuisine;
    private Map<Integer, Calendar> tableCalendarMap;
    private Integer costForOne;

    public Restaurant(String id, User owner, String name, String city, String area, Cuisine cuisine, Map<Integer, Calendar> tableCalendarMap, Integer costForOne) {
        this.id = id;
        this.owner = owner;
        this.name = name;
        this.city = city;
        this.area = area;
        this.cuisine = cuisine;
        this.tableCalendarMap = tableCalendarMap;
        this.costForOne = costForOne;
    }

    public Restaurant() {
    }

    @Override
    public String toString() {
        return "Restaurant{" +
                "id='" + id + '\'' +
                ", owner=" + owner +
                ", name='" + name + '\'' +
                ", city='" + city + '\'' +
                ", area='" + area + '\'' +
                ", cuisine=" + cuisine +
                ", tableCalendarMap=" + tableCalendarMap +
                ", costForOne=" + costForOne +
                '}';
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public User getOwner() {
        return owner;
    }

    public void setOwner(User owner) {
        this.owner = owner;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }

    public Cuisine getCuisine() {
        return cuisine;
    }

    public void setCuisine(Cuisine cuisine) {
        this.cuisine = cuisine;
    }

    public Map<Integer, Calendar> getTableCalendarMap() {
        return tableCalendarMap;
    }

    public void setTableCalendarMap(Map<Integer, Calendar> tableCalendarMap) {
        this.tableCalendarMap = tableCalendarMap;
    }

    public Integer getCostForOne() {
        return costForOne;
    }

    public void setCostForOne(Integer costForOne) {
        this.costForOne = costForOne;
    }
}
