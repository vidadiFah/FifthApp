package com.example.fifthapp;

public class Dish {
    private String name;
    private int imageResId;
    private int price;

    public Dish(String name, int imageResId, int price) {
        this.name = name;
        this.imageResId = imageResId;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public int getImageResId() {
        return imageResId;
    }

    public int getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return "Dish{" +
                "name='" + name + '\'' +
                ", imageResId=" + imageResId +
                ", price=" + price +
                '}';
    }
}
