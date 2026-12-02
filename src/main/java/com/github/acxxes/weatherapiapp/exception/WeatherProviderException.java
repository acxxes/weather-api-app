package com.github.acxxes.weatherapiapp.exception;

// third-party API is down or misbehaving
public class WeatherProviderException extends RuntimeException {
    public WeatherProviderException(String message) {
        super(message);
    }
}
