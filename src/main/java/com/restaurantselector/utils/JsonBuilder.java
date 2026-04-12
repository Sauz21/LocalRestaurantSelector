package com.restaurantselector.utils;

import com.restaurantselector.models.Restaurant;

import java.util.List;

/**
 * Utility class for building JSON strings without an external library.
 * All methods are static -- this class is never instantiated.
 */
public class JsonBuilder {

    private JsonBuilder() {
        // utility class -- no instances
    }

    /**
     * Converts a list of Restaurant objects into a JSON array string.
     *
     * @param restaurants the list to serialize
     * @return a JSON array string, e.g. [{"name":"..."}, ...]
     */
    public static String restaurantListToJson(List<Restaurant> restaurants) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < restaurants.size(); i++) {
            if (i > 0) sb.append(",");
            sb.append(restaurants.get(i).toJson());
        }
        sb.append("]");
        return sb.toString();
    }

    /**
     * Builds a simple JSON error object.
     *
     * @param message the error description
     * @return e.g. {"error": "Invalid coordinates"}
     */
    public static String errorJson(String message) {
        return "{\"error\":\"" + escapeJson(message) + "\"}";
    }

    /**
     * Escapes special characters in a string so it is safe to embed in JSON.
     */
    public static String escapeJson(String raw) {
        if (raw == null) return "";
        return raw.replace("\\", "\\\\")
                   .replace("\"", "\\\"")
                   .replace("\n", "\\n")
                   .replace("\r", "\\r")
                   .replace("\t", "\\t");
    }
}
