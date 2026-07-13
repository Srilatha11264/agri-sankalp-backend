package com.example.demo.service;

import java.util.List;
import com.example.demo.entity.Weather;

public interface WeatherService {

    Weather saveWeather(Weather weather);

    List<Weather> getAllWeather();

    Weather getWeatherById(Long id);

    void deleteWeather(Long id);
}