package com.restaurantselector.utils;

import java.util.List;

public interface RBuilder {
    public RestaurantBuilder placeId(String placeId);
    public RestaurantBuilder name(String name);
    public RestaurantBuilder address(String address);
    public RestaurantBuilder rating(double rating);
    public RestaurantBuilder priceLevel(int priceLevel);
    public RestaurantBuilder isOpen(boolean isOpen);
    public RestaurantBuilder photoReference(String photoReference);
    public RestaurantBuilder types(List<String> types);
}
