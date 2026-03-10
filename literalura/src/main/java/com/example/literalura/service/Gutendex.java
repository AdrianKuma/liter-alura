package com.example.literalura.service;

import org.springframework.stereotype.Service;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

@Service
public class Gutendex {
    private static final String URL_BASE = "https://gutendex.com/books/";
    private final HttpClient httpClient = HttpClient.newHttpClient();


    public String obtenerDatos(String urlComplemento) {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(URL_BASE + urlComplemento))
                .build();
        try {
            HttpResponse<String> response = httpClient.send(
                    request, HttpResponse.BodyHandlers.ofString()
            );
            return response.body();
        } catch (IOException | InterruptedException e) {
            throw new RuntimeException("Error al conectar con Gutendex: " + e.getMessage());
        }

    }
}
