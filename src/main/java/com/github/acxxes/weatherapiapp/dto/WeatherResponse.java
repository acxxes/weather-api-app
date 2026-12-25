package com.github.acxxes.weatherapiapp.dto;

// what my API returns
public record WeatherResponse(String city,
                              double temperature,
                              String conditions,
                              String description) {
}
