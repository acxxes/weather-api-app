package com.github.acxxes.weatherapiapp.controller;

import com.github.acxxes.weatherapiapp.dto.WeatherResponse;
import com.github.acxxes.weatherapiapp.service.WeatherService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

// HTTP endpoint, e.g. GET /weather/{city}
@RestController
public class WeatherController {
    private final WeatherService weatherService;

    public WeatherController(WeatherService weatherService) {
        this.weatherService = weatherService;
    }

    @GetMapping("weather/{city}")
    public WeatherResponse get(@PathVariable String city) {
        return weatherService.findByCity(city);
    }
}
