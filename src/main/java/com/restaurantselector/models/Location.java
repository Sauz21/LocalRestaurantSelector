package com.restaurantselector.models;

/**
 * Represents a geographic coordinate (latitude and longitude).
 */
public class Location {

    private double latitude;
    private double longitude;

    public Location(double latitude, double longitude) {
        // TODO: initialize fields
    }

    public double getLatitude() {
        // TODO
        return 0;
    }

    public double getLongitude() {
        // TODO
        return 0;
    }

    /**
     * Returns a "lat,lng" string formatted for Google API query parameters.
     */
    public String toGoogleFormat() {
        // TODO
        return "";
    }

    @Override
    public String toString() {
        // TODO
        return "";
    }
}
