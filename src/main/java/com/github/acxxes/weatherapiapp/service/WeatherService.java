package com.github.acxxes.weatherapiapp.service;

import com.github.acxxes.weatherapiapp.dto.WeatherResponse;

// core logic; cache check > fetch > map
public class WeatherService {

    public WeatherResponse findByCity(String city) {
        return new WeatherResponse(city);
    }
}
