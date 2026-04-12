package com.restaurantselector.models;

import com.restaurantselector.utils.JsonBuilder;

import java.util.List;
import java.util.Objects;

/**
 * Represents a single restaurant returned from the Google Places API.
 */
public class Restaurant {

    private String placeId;
    private String name;
    private String address;
    private double rating;
    private int priceLevel;       // 0-4 scale from Google
    private boolean isOpen;
    private String photoReference;
    private List<String> types;

    public Restaurant(String placeId, String name, String address,
                      double rating, int priceLevel, boolean isOpen,
                      String photoReference, List<String> types) {
        this.placeId = placeId;
        this.name = name;
        this.address = address;
        this.rating = rating;
        this.priceLevel = priceLevel;
        this.isOpen = isOpen;
        this.photoReference = photoReference;
        this.types = types;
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
     * Converts the numeric price level (0-4) to a dollar-sign string.
     */
    public String getPriceLabel() {
        if (priceLevel <= 0) return "N/A";
        return "$".repeat(priceLevel);
    }

    /**
     * Serializes this restaurant to a JSON string for sending to the frontend.
     */
    public String toJson() {
        StringBuilder sb = new StringBuilder();
        sb.append("{");
        sb.append("\"placeId\":\"").append(JsonBuilder.escapeJson(placeId)).append("\",");
        sb.append("\"name\":\"").append(JsonBuilder.escapeJson(name)).append("\",");
        sb.append("\"address\":\"").append(JsonBuilder.escapeJson(address)).append("\",");
        sb.append("\"rating\":").append(rating).append(",");
        sb.append("\"priceLevel\":").append(priceLevel).append(",");
        sb.append("\"priceLabel\":\"").append(getPriceLabel()).append("\",");
        sb.append("\"isOpen\":").append(isOpen).append(",");
        sb.append("\"photoReference\":\"").append(JsonBuilder.escapeJson(photoReference != null ? photoReference : "")).append("\",");
        sb.append("\"types\":[");
        if (types != null) {
            for (int i = 0; i < types.size(); i++) {
                if (i > 0) sb.append(",");
                sb.append("\"").append(JsonBuilder.escapeJson(types.get(i))).append("\"");
            }
        }
        sb.append("]");
        sb.append("}");
        return sb.toString();
    }

    @Override
    public String toString() {
        return name + " (" + address + ") - " + rating + " stars, " + getPriceLabel();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Restaurant that = (Restaurant) o;
        return Objects.equals(placeId, that.placeId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(placeId);
    }
}
