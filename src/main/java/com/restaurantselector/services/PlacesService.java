package com.restaurantselector.services;

import com.restaurantselector.models.Location;
import com.restaurantselector.models.Restaurant;
import com.restaurantselector.utils.RestaurantBuilder;
import com.restaurantselector.utils.RestaurantDirector;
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
 * Handles all communication with the Google Places API (New).
 * Fetches nearby restaurants based on a location and radius.
 */
public class PlacesService {

    private static final String NEARBY_SEARCH_URL =
            "https://places.googleapis.com/v1/places:searchNearby";

    private final String apiKey;
    private final HttpClient httpClient;

    public PlacesService(String apiKey) {
        this.apiKey = apiKey;
        this.httpClient = HttpClient.newHttpClient();
    }

    /**
     * Queries the Google Places API (New) for restaurants near the given location.
     *
     * @param location the user's current coordinates
     * @param radiusMeters search radius in meters (max 50000)
     * @return a list of Restaurant objects found within the radius
     */
    public List<Restaurant> getNearbyRestaurants(Location location, int radiusMeters)
            throws IOException, InterruptedException {

        String requestBody = buildRequestBody(location, radiusMeters);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(NEARBY_SEARCH_URL))
                .header("Content-Type", "application/json")
                .header("X-Goog-Api-Key", apiKey)
                .header("X-Goog-FieldMask",
                        "places.id,places.displayName,places.formattedAddress,"
                        + "places.rating,places.priceLevel,places.currentOpeningHours,"
                        + "places.photos,places.types")
                .POST(HttpRequest.BodyPublishers.ofString(requestBody))
                .build();

        HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() != 200) {
            System.err.println("Places API HTTP " + response.statusCode());
            System.err.println("Places API response: " + response.body());
            return new ArrayList<>();
        }

        return parseResponse(response.body());
    }

    private String buildRequestBody(Location location, int radiusMeters) {
        return "{"
                + "\"includedTypes\":[\"restaurant\"],"
                + "\"maxResultCount\":20,"
                + "\"locationRestriction\":{"
                +   "\"circle\":{"
                +     "\"center\":{"
                +       "\"latitude\":" + location.getLatitude() + ","
                +       "\"longitude\":" + location.getLongitude()
                +     "},"
                +     "\"radius\":" + radiusMeters
                +   "}"
                + "}"
                + "}";
    }

    private List<Restaurant> parseResponse(String responseBody) {
        List<Restaurant> restaurants = new ArrayList<>();

        JsonObject root = JsonParser.parseString(responseBody).getAsJsonObject();

        if (!root.has("places")) {
            System.err.println("Places API: no 'places' in response");
            return restaurants;
        }

        JsonArray places = root.getAsJsonArray("places");
        for (JsonElement element : places) {
            JsonObject place = element.getAsJsonObject();

            String placeId = place.has("id") ? place.get("id").getAsString() : "";

            String name = "Unknown";
            if (place.has("displayName")) {
                JsonObject displayName = place.getAsJsonObject("displayName");
                if (displayName.has("text")) {
                    name = displayName.get("text").getAsString();
                }
            }

            String address = place.has("formattedAddress")
                    ? place.get("formattedAddress").getAsString() : "";

            double rating = place.has("rating") ? place.get("rating").getAsDouble() : 0.0;

            int priceLevel = 0;
            if (place.has("priceLevel")) {
                String priceLevelStr = place.get("priceLevel").getAsString();
                switch (priceLevelStr) {
                    case "PRICE_LEVEL_INEXPENSIVE": priceLevel = 1; break;
                    case "PRICE_LEVEL_MODERATE":    priceLevel = 2; break;
                    case "PRICE_LEVEL_EXPENSIVE":   priceLevel = 3; break;
                    case "PRICE_LEVEL_VERY_EXPENSIVE": priceLevel = 4; break;
                    default: priceLevel = 0;
                }
            }

            boolean isOpen = false;
            if (place.has("currentOpeningHours")) {
                JsonObject hours = place.getAsJsonObject("currentOpeningHours");
                if (hours.has("openNow")) {
                    isOpen = hours.get("openNow").getAsBoolean();
                }
            }

            String photoReference = "";
            if (place.has("photos")) {
                JsonArray photos = place.getAsJsonArray("photos");
                if (photos.size() > 0) {
                    JsonObject photo = photos.get(0).getAsJsonObject();
                    if (photo.has("name")) {
                        photoReference = photo.get("name").getAsString();
                    }
                }
            }

            List<String> types = new ArrayList<>();
            if (place.has("types")) {
                for (JsonElement t : place.getAsJsonArray("types")) {
                    types.add(t.getAsString());
                }
            }

            RestaurantBuilder builder = new RestaurantBuilder();
            builder.placeId(placeId)
                   .name(name)
                   .address(address)
                   .rating(rating)
                   .priceLevel(priceLevel)
                   .isOpen(isOpen)
                   .photoReference(photoReference)
                   .types(types);

            restaurants.add(builder.build());
        }

        return restaurants;
    }
}
