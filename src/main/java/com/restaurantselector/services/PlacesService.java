package com.restaurantselector.services;

import com.restaurantselector.models.Location;
import com.restaurantselector.models.Restaurant;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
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
        this.apiKey = apiKey;
        this.httpClient = HttpClient.newHttpClient();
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
        String url = buildRequestUrl(location, radiusMeters);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();

        HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
        return parseResponse(response.body());
    }

    /**
     * Builds the full Places API query URL from the given parameters.
     */
    private String buildRequestUrl(Location location, int radiusMeters) {
        return PLACES_BASE_URL
                + "?location=" + location.toGoogleFormat()
                + "&radius=" + radiusMeters
                + "&type=restaurant"
                + "&key=" + apiKey;
    }

    /**
     * Parses the raw JSON response body from the Places API into Restaurant objects.
     */
    private List<Restaurant> parseResponse(String responseBody) {
        List<Restaurant> restaurants = new ArrayList<>();

        JsonObject root = JsonParser.parseString(responseBody).getAsJsonObject();
        String status = root.get("status").getAsString();

        if (!"OK".equals(status)) {
            return restaurants;
        }

        JsonArray results = root.getAsJsonArray("results");
        for (JsonElement element : results) {
            JsonObject place = element.getAsJsonObject();

            String placeId = place.has("place_id") ? place.get("place_id").getAsString() : "";
            String name = place.has("name") ? place.get("name").getAsString() : "Unknown";
            String address = place.has("vicinity") ? place.get("vicinity").getAsString() : "";
            double rating = place.has("rating") ? place.get("rating").getAsDouble() : 0.0;
            int priceLevel = place.has("price_level") ? place.get("price_level").getAsInt() : 0;

            boolean isOpen = false;
            if (place.has("opening_hours")) {
                JsonObject hours = place.getAsJsonObject("opening_hours");
                if (hours.has("open_now")) {
                    isOpen = hours.get("open_now").getAsBoolean();
                }
            }

            String photoReference = "";
            if (place.has("photos")) {
                JsonArray photos = place.getAsJsonArray("photos");
                if (photos.size() > 0) {
                    photoReference = photos.get(0).getAsJsonObject()
                            .get("photo_reference").getAsString();
                }
            }

            List<String> types = new ArrayList<>();
            if (place.has("types")) {
                for (JsonElement t : place.getAsJsonArray("types")) {
                    types.add(t.getAsString());
                }
            }

            restaurants.add(new Restaurant(placeId, name, address, rating,
                    priceLevel, isOpen, photoReference, types));
        }

        return restaurants;
    }
}
