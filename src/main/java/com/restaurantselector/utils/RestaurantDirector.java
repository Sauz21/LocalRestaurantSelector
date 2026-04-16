package com.restaurantselector.utils;

import java.util.ArrayList;
import java.util.Arrays;

public class RestaurantDirector {
    public void emptyBuilder(RestaurantBuilder builder) {
        builder.placeId("")
               .name("")
               .address("")
               .rating(0.0)
               .priceLevel(0)
               .isOpen(false)
               .photoReference("")
               .types(new ArrayList<String>());
    }

    public void testBuilder(RestaurantBuilder builder) {
        builder.placeId("placeId")
               .name("name")
               .address("address")
               .rating(0.0)
               .priceLevel(0)
               .isOpen(true)
               .photoReference("photoReference")
               .types(new ArrayList<>(Arrays.asList("type1", "type2")));
    }
}
