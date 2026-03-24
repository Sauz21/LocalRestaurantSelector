package com.restaurantselector.services;

import com.restaurantselector.models.Location;
import com.restaurantselector.models.Restaurant;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;

/**
 * Handles all communication with the Google Places API.
 * Fetches nearby restaurants based on a location and radius.
 */
public class PlacesService {

    private static final String PLACES_BASE_URL =
            "https://maps.googleapis.com/maps/api/place/nearbysearch/json";

    private final String apiKey;
    private final HttpClient httpClient;

    public PlacesService(String apiKey) {
        // TODO: initialize fields
    }

    /**
     * Queries the Google Places API for restaurants near the given location.
     *
     * @param location the user's current coordinates
     * @param radiusMeters search radius in meters (max 50000)
     * @return a list of Restaurant objects found within the radius
     */
    public List<Restaurant> getNearbyRestaurants(Location location, int radiusMeters)
            throws IOException, InterruptedException {
        // TODO: build the URL, fire an HttpRequest, parse the JSON response
        return List.of();
    }

    /**
     * Builds the full Places API query URL from the given parameters.
     */
    private String buildRequestUrl(Location location, int radiusMeters) {
        // TODO
        return "";
    }

    /**
     * Parses the raw JSON response body from the Places API into Restaurant objects.
     */
    private List<Restaurant> parseResponse(String responseBody) {
        // TODO
        return List.of();
    }
}
