package com.angel.conversormoneda;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

public class ApiCliente {

    private static final String API_KEY = "212c8e8b0f86a1e39c5407f9";

    public static double obtenerTasa(String monedaBase, String monedaDestino)
            throws IOException, InterruptedException {

        String url = "https://v6.exchangerate-api.com/v6/"
                + API_KEY + "/pair/"
                + monedaBase + "/"
                + monedaDestino;

        // Crear cliente HTTP
        HttpClient cliente = HttpClient.newHttpClient();

        // Crear solicitud
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();

        // Enviar solicitud
        HttpResponse<String> respuesta =
                cliente.send(request, HttpResponse.BodyHandlers.ofString());

        // Convertir respuesta a JSON
        JsonElement elemento = JsonParser.parseString(respuesta.body());
        JsonObject objectRoot = elemento.getAsJsonObject();

        double tasa = objectRoot.get("conversion_rate").getAsDouble();

        return tasa;
    }
}