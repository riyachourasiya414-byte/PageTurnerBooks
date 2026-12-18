package com.pageturner.config;

import com.sun.net.httpserver.HttpServer;

import java.io.InputStream;
import java.net.InetSocketAddress;

/**
 * Test settings. The tests run on the demo site stored in src/test/resources/site.
 * A tiny built-in web server starts once and serves that site, so no internet is needed.
 */
public class TestConfig {

    public static final int EXPLICIT_WAIT_SECONDS = 10;
    public static final int IMPLICIT_WAIT_SECONDS = 5;
    public static final int PAGE_LOAD_TIMEOUT_SECONDS = 30;

    private static String baseUrl;

    public static synchronized String getBaseUrl() {
        if (baseUrl == null) {
            baseUrl = startDemoSite();
        }
        return baseUrl;
    }

    private static String startDemoSite() {
        try {
            HttpServer server = HttpServer.create(new InetSocketAddress("localhost", 0), 0);
            server.createContext("/", exchange -> {
                try (InputStream page = TestConfig.class.getClassLoader().getResourceAsStream("site/index.html")) {
                    byte[] body = page.readAllBytes();
                    exchange.getResponseHeaders().add("Content-Type", "text/html; charset=utf-8");
                    exchange.sendResponseHeaders(200, body.length);
                    exchange.getResponseBody().write(body);
                } finally {
                    exchange.close();
                }
            });
            server.start();
            return "http://localhost:" + server.getAddress().getPort();
        } catch (Exception e) {
            throw new RuntimeException("Could not start demo site", e);
        }
    }
}
