package com.restaurantselector.utils;

import com.restaurantselector.models.Restaurant;

import java.util.List;

/**
 * Utility class for building JSON strings without an external library.
 * All methods are static — this class is never instantiated.
 */
public class JsonBuilder {

    private JsonBuilder() {
        // utility class — no instances
    }

    /**
     * Converts a list of Restaurant objects into a JSON array string.
     *
     * @param restaurants the list to serialize
     * @return a JSON array string, e.g. [{"name":"..."}, ...]
     */
    public static String restaurantListToJson(List<Restaurant> restaurants) {
        // TODO
        return "[]";
    }

    /**
     * Builds a simple JSON error object.
     *
     * @param message the error description
     * @return e.g. {"error": "Invalid coordinates"}
     */
    public static String errorJson(String message) {
        // TODO
        return "{\"error\": \"\"}";
    }

    /**
     * Escapes special characters in a string so it is safe to embed in JSON.
     */
    public static String escapeJson(String raw) {
        // TODO: escape \, ", newlines, tabs
        return raw;
    }
}
