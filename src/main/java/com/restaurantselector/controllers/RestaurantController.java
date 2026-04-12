package com.restaurantselector.controllers;

import com.restaurantselector.models.Location;
import com.restaurantselector.models.Restaurant;
import com.restaurantselector.services.LocationService;
import com.restaurantselector.services.PlacesService;
import com.restaurantselector.utils.JsonBuilder;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;

import java.io.IOException;
import java.io.OutputStream;
import java.net.URI;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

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
        this.placesService = placesService;
        this.locationService = locationService;
    }

    /**
     * Entry point for every incoming HTTP request to this route.
     */
    @Override
    public void handle(HttpExchange exchange) throws IOException {
        // Add CORS headers
        exchange.getResponseHeaders().set("Access-Control-Allow-Origin", "*");
        exchange.getResponseHeaders().set("Content-Type", "application/json");

        if (!"GET".equalsIgnoreCase(exchange.getRequestMethod())) {
            sendResponse(exchange, 405, JsonBuilder.errorJson("Method not allowed"));
            return;
        }

        try {
            Map<String, String> params = parseQueryParams(exchange.getRequestURI());

            String latStr = params.get("lat");
            String lngStr = params.get("lng");
            String radiusStr = params.get("radius");

            if (latStr == null || lngStr == null || radiusStr == null) {
                sendResponse(exchange, 400, JsonBuilder.errorJson("Missing required parameters: lat, lng, radius"));
                return;
            }

            Location location = locationService.parseLocation(latStr, lngStr);
            int radius = locationService.validateRadius(Integer.parseInt(radiusStr.trim()));

            List<Restaurant> restaurants = placesService.getNearbyRestaurants(location, radius);
            String json = JsonBuilder.restaurantListToJson(restaurants);

            sendResponse(exchange, 200, json);

        } catch (IllegalArgumentException e) {
            sendResponse(exchange, 400, JsonBuilder.errorJson(e.getMessage()));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            sendResponse(exchange, 500, JsonBuilder.errorJson("Request interrupted"));
        } catch (Exception e) {
            sendResponse(exchange, 500, JsonBuilder.errorJson("Internal server error: " + e.getMessage()));
        }
    }

    /**
     * Parses a raw query string ("lat=29.7&lng=-95.3&radius=5000")
     * into a key-value map.
     */
    private Map<String, String> parseQueryParams(URI requestUri) {
        Map<String, String> params = new HashMap<>();
        String query = requestUri.getQuery();
        if (query == null || query.isEmpty()) {
            return params;
        }
        for (String pair : query.split("&")) {
            String[] kv = pair.split("=", 2);
            if (kv.length == 2) {
                params.put(kv[0], kv[1]);
            }
        }
        return params;
    }

    /**
     * Sends an HTTP response with the given status code and JSON body.
     */
    private void sendResponse(HttpExchange exchange, int statusCode, String jsonBody)
            throws IOException {
        byte[] bytes = jsonBody.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        exchange.sendResponseHeaders(statusCode, bytes.length);
        try (OutputStream os = exchange.getResponseBody()) {
            os.write(bytes);
        }
    }
}
