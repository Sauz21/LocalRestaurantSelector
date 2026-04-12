package com.restaurantselector.controllers;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/**
 * Serves static files (HTML, CSS, JS) from the resources/web directory.
 * Mapped to the root route "/" so the browser can load the frontend.
 */
public class StaticFileController implements HttpHandler {

    private final String webRoot;

    public StaticFileController(String webRootPath) {
        this.webRoot = webRootPath;
    }

    /**
     * Resolves the requested URL path to a file in webRoot and serves it.
     * Defaults to index.html for the root path.
     */
    @Override
    public void handle(HttpExchange exchange) throws IOException {
        String path = exchange.getRequestURI().getPath();

        // Default to index.html for root
        if ("/".equals(path)) {
            path = "/index.html";
        }

        // Load from classpath resources
        String resourcePath = webRoot + path;
        InputStream is = getClass().getResourceAsStream(resourcePath);

        if (is == null) {
            String notFound = "404 - File not found";
            exchange.sendResponseHeaders(404, notFound.length());
            try (OutputStream os = exchange.getResponseBody()) {
                os.write(notFound.getBytes());
            }
            return;
        }

        byte[] fileBytes = is.readAllBytes();
        is.close();

        String mimeType = detectMimeType(path);
        exchange.getResponseHeaders().set("Content-Type", mimeType);
        exchange.sendResponseHeaders(200, fileBytes.length);
        try (OutputStream os = exchange.getResponseBody()) {
            os.write(fileBytes);
        }
    }

    /**
     * Returns the appropriate MIME type string for a given file extension.
     */
    private String detectMimeType(String filename) {
        if (filename.endsWith(".html")) return "text/html";
        if (filename.endsWith(".css"))  return "text/css";
        if (filename.endsWith(".js"))   return "application/javascript";
        if (filename.endsWith(".json")) return "application/json";
        if (filename.endsWith(".png"))  return "image/png";
        if (filename.endsWith(".jpg") || filename.endsWith(".jpeg")) return "image/jpeg";
        if (filename.endsWith(".svg"))  return "image/svg+xml";
        return "text/plain";
    }
}
