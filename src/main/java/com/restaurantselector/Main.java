package com.restaurantselector;

import com.restaurantselector.controllers.RestaurantController;
import com.restaurantselector.controllers.StaticFileController;
import com.restaurantselector.services.LocationService;
import com.restaurantselector.services.PlacesService;

import com.sun.net.httpserver.HttpServer;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.concurrent.Executors;

/**
 * Application entry point.
 *
 * Starts a lightweight Java HTTP server, registers route handlers,
 * and opens the browser to the frontend automatically.
 *
 * Usage: java -jar LocalRestaurantSelector.jar <GOOGLE_API_KEY>
 */
public class Main {

    private static final int PORT = 8080;

    public static void main(String[] args) throws IOException {
        // 1. Read API key from args[0], environment variable, or .env file
        String apiKey = resolveApiKey(args);
        if (apiKey == null || apiKey.isBlank()) {
            System.err.println("ERROR: Google Places API key is required.");
            System.err.println("Usage: java -jar LocalRestaurantSelector.jar <API_KEY>");
            System.err.println("   or: set GOOGLE_PLACES_API_KEY environment variable");
            System.err.println("   or: create a .env file with GOOGLE_PLACES_API_KEY=your_key");
            System.exit(1);
        }

        // 2. Instantiate services and controllers
        PlacesService placesService = new PlacesService(apiKey);
        LocationService locationService = new LocationService();
        RestaurantController restaurantController = new RestaurantController(placesService, locationService);
        StaticFileController staticFileController = new StaticFileController("/web");

        // 3. Create HttpServer bound to PORT
        HttpServer server = HttpServer.create(new InetSocketAddress(PORT), 0);

        // 4. Register routes
        server.createContext("/api/restaurants", restaurantController);
        server.createContext("/", staticFileController);

        // 5. Set a thread-pool executor and start the server
        server.setExecutor(Executors.newFixedThreadPool(10));
        server.start();

        // 6. Print the local URL
        System.out.println("==========================================");
        System.out.println("  Local Restaurant Selector is running!");
        System.out.println("  Open: http://localhost:" + PORT);
        System.out.println("==========================================");
    }

    /**
     * Resolves the API key from (in priority order):
     *   1. Command-line argument
     *   2. GOOGLE_PLACES_API_KEY environment variable
     *   3. .env file in the current directory
     */
    private static String resolveApiKey(String[] args) {
        // 1. Command-line argument
        if (args.length > 0 && !args[0].isBlank()) {
            return args[0].trim();
        }

        // 2. Environment variable
        String envKey = System.getenv("GOOGLE_PLACES_API_KEY");
        if (envKey != null && !envKey.isBlank()) {
            return envKey.trim();
        }

        // 3. .env file
        Path envFile = Path.of(".env");
        if (Files.exists(envFile)) {
            try (BufferedReader reader = new BufferedReader(new FileReader(envFile.toFile()))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    line = line.trim();
                    if (line.startsWith("GOOGLE_PLACES_API_KEY=")) {
                        return line.substring("GOOGLE_PLACES_API_KEY=".length()).trim();
                    }
                }
            } catch (IOException e) {
                System.err.println("Warning: could not read .env file: " + e.getMessage());
            }
        }

        return null;
    }
}
