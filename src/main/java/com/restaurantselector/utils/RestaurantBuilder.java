package com.restaurantselector.utils;

import java.util.List;

import com.restaurantselector.models.Restaurant;

public class RestaurantBuilder implements RBuilder{

    private String placeId;
    private String name;
    private String address;
    private double rating;
    private int priceLevel;       // 0-4 scale from Google
    private boolean isOpen;
    private String photoReference;
    private List<String> types;

    @Override
    public RestaurantBuilder placeId(String placeId) {
        this.placeId = placeId;
        return this;
    }

    @Override
    public RestaurantBuilder name(String name) {
       this.name = name;
       return this;
    }

    @Override
    public RestaurantBuilder address(String address) {
        this.address = address;
        return this;
    }

    @Override
    public RestaurantBuilder rating(double rating) {
        this.rating = rating;
        return this;
    }

    @Override
    public RestaurantBuilder priceLevel(int priceLevel) {
        this.priceLevel = priceLevel;
        return this;
    }

    @Override
    public RestaurantBuilder isOpen(boolean isOpen) {
        this.isOpen = isOpen;
        return this;
    }        

    @Override
    public RestaurantBuilder photoReference(String photoReference) {
        this.photoReference = photoReference;
        return this;
    }

    @Override
    public RestaurantBuilder types(List<String> types) {
        this.types = types;
        return this;
    }

    public Restaurant build() {
        return new Restaurant(placeId, name, address, rating, priceLevel, 
            isOpen, photoReference, types);
    }

}
