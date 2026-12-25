package com.github.acxxes.weatherapiapp.service;

import com.github.acxxes.weatherapiapp.dto.WeatherResponse;
import org.springframework.stereotype.Service;

// core logic; cache check > fetch > map
@Service
public class WeatherService {

    public WeatherResponse findByCity(String city) {
        return new WeatherResponse(city, 24.4, "Cloudy Weather", "Berlin ist: Lass los");
    }
}
