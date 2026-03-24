package com.restaurantselector.controllers;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * Serves static files (HTML, CSS, JS) from the resources/web directory.
 * Mapped to the root route "/" so the browser can load the frontend.
 */
public class StaticFileController implements HttpHandler {

    private final Path webRoot;

    public StaticFileController(String webRootPath) {
        // TODO: initialize webRoot
    }

    /**
     * Resolves the requested URL path to a file in webRoot and serves it.
     * Defaults to index.html for the root path.
     */
    @Override
    public void handle(HttpExchange exchange) throws IOException {
        // TODO:
        //   1. Resolve requested path relative to webRoot
        //   2. Detect MIME type (text/html, text/css, application/javascript)
        //   3. Read and stream the file bytes back to the client
        //   4. Return 404 if the file does not exist
    }

    /**
     * Returns the appropriate MIME type string for a given file extension.
     */
    private String detectMimeType(String filename) {
        // TODO
        return "text/plain";
    }
}
