package com.restaurantselector.services;

import com.restaurantselector.models.Location;

/**
 * Resolves user location.
 * The browser sends the user's coordinates via the Geolocation API;
 * this service validates and wraps them into a Location object.
 */
public class LocationService {

    private static final double MIN_LAT = -90.0;
    private static final double MAX_LAT = 90.0;
    private static final double MIN_LNG = -180.0;
    private static final double MAX_LNG = 180.0;

    /**
     * Creates a validated Location from raw latitude and longitude strings
     * received from the frontend HTTP request.
     *
     * @param latStr raw latitude string from request parameters
     * @param lngStr raw longitude string from request parameters
     * @return a validated Location object
     * @throws IllegalArgumentException if the coordinates are out of valid range
     */
    public Location parseLocation(String latStr, String lngStr) {
        if (latStr == null || lngStr == null) {
            throw new IllegalArgumentException("Latitude and longitude are required");
        }

        double lat;
        double lng;
        try {
            lat = Double.parseDouble(latStr.trim());
            lng = Double.parseDouble(lngStr.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid coordinate format");
        }

        if (lat < MIN_LAT || lat > MAX_LAT) {
            throw new IllegalArgumentException("Latitude must be between -90 and 90");
        }
        if (lng < MIN_LNG || lng > MAX_LNG) {
            throw new IllegalArgumentException("Longitude must be between -180 and 180");
        }

        return new Location(lat, lng);
    }

    /**
     * Validates that a given radius (in meters) is within acceptable bounds.
     *
     * @param radiusMeters the requested radius
     * @return the clamped, valid radius
     */
    public int validateRadius(int radiusMeters) {
        return Math.max(100, Math.min(50000, radiusMeters));
    }
}
