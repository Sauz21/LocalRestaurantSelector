package com.restaurantselector;

import com.restaurantselector.controllers.RestaurantController;
import com.restaurantselector.controllers.StaticFileController;
import com.restaurantselector.services.LocationService;
import com.restaurantselector.services.PlacesService;

import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.net.InetSocketAddress;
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
        // TODO:
        //   1. Read API key from args[0] (or an environment variable)
        //   2. Instantiate services and controllers
        //   3. Create HttpServer bound to PORT
        //   4. Register routes:
        //        /            → StaticFileController
        //        /api/restaurants → RestaurantController
        //   5. Set a thread-pool executor and start the server
        //   6. Print the local URL so the user can open it
    }
}
