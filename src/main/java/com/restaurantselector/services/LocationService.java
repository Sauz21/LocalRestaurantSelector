package com.restaurantselector.services;

import com.restaurantselector.models.Location;

/**
 * Resolves user location.
 * The browser sends the user's coordinates via the Geolocation API;
 * this service validates and wraps them into a Location object.
 */
public class LocationService {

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
        // TODO: parse, validate range (-90 to 90 lat, -180 to 180 lng), return Location
        return null;
    }

    /**
     * Validates that a given radius (in meters) is within acceptable bounds.
     *
     * @param radiusMeters the requested radius
     * @return the clamped, valid radius
     */
    public int validateRadius(int radiusMeters) {
        // TODO: clamp between 100 m and 50,000 m (Google Places max)
        return radiusMeters;
    }
}
