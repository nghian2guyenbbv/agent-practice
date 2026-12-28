package com.javatechie.tool;

import com.fasterxml.jackson.databind.JsonNode;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Map;

@Component
public class RealtimeDataTool {

    private final RestTemplate restTemplate;

    public RealtimeDataTool(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    // Open-Meteo is free and needs no API key
    @Tool(description = "Get current weather for a given city")
    public String getWeatherInformation(@ToolParam(description = "City name, e.g. Hanoi") String city) {
        System.out.println("TOOL Calling : -- Fetching weather for " + city);
        JsonNode geo = restTemplate.getForObject(
                "https://geocoding-api.open-meteo.com/v1/search?count=1&name={city}", JsonNode.class,
                Map.of("city", city));
        JsonNode place = geo == null ? null : geo.path("results").path(0);
        if (place == null || place.isMissingNode()) {
            return "City not found: " + city;
        }
        return restTemplate.getForObject(
                "https://api.open-meteo.com/v1/forecast?latitude={lat}&longitude={lon}"
                        + "&current=temperature_2m,relative_humidity_2m,wind_speed_10m,weather_code",
                String.class,
                Map.of("lat", place.path("latitude").asText(), "lon", place.path("longitude").asText()));
    }

    @Tool(description = "Get current time for a given time zone, e.g. Asia/Ho_Chi_Minh")
    public String getCurrentTime(@ToolParam(description = "IANA time zone id") String zone) {
        System.out.println("TOOL Calling : -- Fetching time for " + zone);
        try {
            return LocalDateTime.now(ZoneId.of(zone))
                    .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")) + " (" + zone + ")";
        } catch (Exception e) {
            return "Unknown time zone: " + zone;
        }
    }
}
