package com.SkyLightLabs.weatherAPI.Service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import com.SkyLightLabs.weatherAPI.DTO.WeatherDTO;
import com.SkyLightLabs.weatherAPI.Model.Weather;
@Service
public class WeatherService {
    @Value("${api1.key}")
    String API_KEY;
    @Value("${api1.url}")
    String url;
    private RestTemplate restTemplate = new RestTemplate();

    @Cacheable(value="weatherdto",key="#city")
    public WeatherDTO getWeather(String city)throws NullPointerException{
        System.out.println("--- CALLING EXTERNAL API FOR: " + city + " ---");
        ResponseEntity<Weather> response = restTemplate.exchange(String.format(url,API_KEY,city),HttpMethod.GET,null, Weather.class);
        Weather weather = response.getBody();
        if(weather == null) throw new NullPointerException();
        WeatherDTO dto = new WeatherDTO(city,
        weather.getCurrent().getTemperature(),
            weather.getCurrent().getFeelslike(),
            weather.getCurrent().is_day,
            weather.getCurrent().getHumidity(),
            weather.getCurrent().getWind_speed(),
            weather.getCurrent().getPressure(),
            weather.getCurrent().getVisibility(),
            weather.getCurrent().getCloudcover()
        );
        return dto;
    }
}
