package com.restaurantselector.models;

/**
 * Represents a geographic coordinate (latitude and longitude).
 */
public class Location {

    private double latitude;
    private double longitude;

    public Location(double latitude, double longitude) {
        this.latitude = latitude;
        this.longitude = longitude;
    }

    public double getLatitude() {
        return latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    /**
     * Returns a "lat,lng" string formatted for Google API query parameters.
     */
    public String toGoogleFormat() {
        return latitude + "," + longitude;
    }

    @Override
    public String toString() {
        return "Location{lat=" + latitude + ", lng=" + longitude + "}";
    }
}
