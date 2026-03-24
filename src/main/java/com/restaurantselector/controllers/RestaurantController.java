package com.restaurantselector.controllers;

import com.restaurantselector.models.Location;
import com.restaurantselector.models.Restaurant;
import com.restaurantselector.services.LocationService;
import com.restaurantselector.services.PlacesService;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;

import java.io.IOException;
import java.io.OutputStream;
import java.net.URI;
import java.util.List;

/**
 * HTTP handler that receives a search request from the frontend,
 * calls PlacesService, and returns the restaurant list as JSON.
 *
 * Mapped to: GET /api/restaurants?lat=...&lng=...&radius=...
 */
public class RestaurantController implements HttpHandler {

    private final PlacesService placesService;
    private final LocationService locationService;

    public RestaurantController(PlacesService placesService, LocationService locationService) {
        // TODO: initialize fields
    }

    /**
     * Entry point for every incoming HTTP request to this route.
     */
    @Override
    public void handle(HttpExchange exchange) throws IOException {
        // TODO:
        //   1. Parse query parameters (lat, lng, radius)
        //   2. Validate location via locationService
        //   3. Fetch restaurants via placesService
        //   4. Serialize list to JSON
        //   5. Write JSON response with 200 status
    }

    /**
     * Parses a raw query string ("lat=29.7&lng=-95.3&radius=5000")
     * into a key-value map.
     */
    private java.util.Map<String, String> parseQueryParams(URI requestUri) {
        // TODO
        return java.util.Map.of();
    }

    /**
     * Sends an HTTP response with the given status code and JSON body.
     */
    private void sendResponse(HttpExchange exchange, int statusCode, String jsonBody)
            throws IOException {
        // TODO
    }
}
