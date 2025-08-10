package com.example.weatherdiary.service;

import com.example.weatherdiary.entity.Weather;
import com.example.weatherdiary.repository.WeatherRepository;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDate;

@Service
public class WeatherService {

    private final WeatherRepository weatherRepository;
    private final RestTemplate restTemplate;

    // application.properties에서 API 키 주입받기
    @Value("${openweathermap.api.key}")
    private String apiKey;

    public WeatherService(WeatherRepository weatherRepository) {
        this.weatherRepository = weatherRepository;
        this.restTemplate = new RestTemplate();
    }

    public Weather getWeather(String date) {
        String url = "https://api.openweathermap.org/data/2.5/weather?q=Seoul&appid=" + apiKey + "&units=metric";

        // OpenWeatherMap API 호출 후 응답 받기
        String response = restTemplate.getForObject(url, String.class);

        // JSON 파싱
        JSONObject json = new JSONObject(response);
        JSONObject main = json.getJSONObject("main");
        double temperature = main.getDouble("temp");
        String weatherMain = json.getJSONArray("weather").getJSONObject(0).getString("main");
        String description = json.getJSONArray("weather").getJSONObject(0).getString("description");

        // Weather 엔티티 생성 및 데이터 세팅
        Weather newWeather = new Weather();
        newWeather.setDate(LocalDate.parse(date));
        newWeather.setTemperature(temperature);
        newWeather.setMain(weatherMain);
        newWeather.setDescription(description);

        // DB 저장 후 반환
        return weatherRepository.save(newWeather);
    }
}