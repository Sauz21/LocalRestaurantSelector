package com.restaurantselector.models;

import java.util.List;

/**
 * Represents a single restaurant returned from the Google Places API.
 */
public class Restaurant {

    private String placeId;
    private String name;
    private String address;
    private double rating;
    private int priceLevel;       // 0–4 scale from Google
    private boolean isOpen;
    private String photoReference;
    private List<String> types;

    public Restaurant(String placeId, String name, String address,
                      double rating, int priceLevel, boolean isOpen,
                      String photoReference, List<String> types) {
        // TODO: initialize fields
    }

    // ------------------------------------------------------------------ //
    // Getters                                                              //
    // ------------------------------------------------------------------ //

    public String getPlaceId() { return placeId; }
    public String getName()    { return name; }
    public String getAddress() { return address; }
    public double getRating()  { return rating; }
    public int getPriceLevel() { return priceLevel; }
    public boolean isOpen()    { return isOpen; }
    public String getPhotoReference() { return photoReference; }
    public List<String> getTypes()    { return types; }

    /**
     * Converts the numeric price level (0–4) to a dollar-sign string.
     */
    public String getPriceLabel() {
        // TODO
        return "";
    }

    /**
     * Serializes this restaurant to a JSON string for sending to the frontend.
     */
    public String toJson() {
        // TODO
        return "{}";
    }

    @Override
    public String toString() {
        // TODO
        return "";
    }

    @Override
    public boolean equals(Object o) {
        // TODO: compare by placeId
        return false;
    }

    @Override
    public int hashCode() {
        // TODO: hash by placeId
        return 0;
    }
}
