package com.example.weatherdiary.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Service
public class WeatherApiService {

    @Value("${openweathermap.api.key}")
    private String apiKey;

    private final RestTemplate restTemplate = new RestTemplate();

    public Map getWeather(String date) {
        // 실제 API 호출 URL 예시 (현재 날씨)
        String url = "https://api.openweathermap.org/data/2.5/weather?q=Seoul&appid=" + apiKey + "&units=metric";

        // 응답을 Map으로 받음 (JSON -> Map)
        Map response = restTemplate.getForObject(url, Map.class);
        return response;
    }
}