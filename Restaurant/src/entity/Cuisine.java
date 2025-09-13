package entity;

import constants.FoodType;

public class Cuisine {
    private String name;
    private Double price;
    private FoodType foodType;

    public Cuisine(String name, Double price, FoodType foodType) {
        this.name = name;
        this.price = price;
        this.foodType = foodType;
    }

    public Cuisine() {
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public FoodType getFoodType() {
        return foodType;
    }

    public void setFoodType(FoodType foodType) {
        this.foodType = foodType;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
