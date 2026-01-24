package com.SkyLightLabs.weatherAPI.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.SkyLightLabs.weatherAPI.Service.WeatherService;

@RestController
public class WeatherController {
    @Autowired
    private WeatherService service;
    @GetMapping("/weather")
    public ResponseEntity<?> getWeather(@RequestParam(value = "city",required = false,defaultValue = "Durgapur") String city){
        try {
            return new ResponseEntity<>(service.getWeather(city.toLowerCase()),HttpStatus.OK);
        } catch (NullPointerException e) {
            return new ResponseEntity<>("Currently service is down",HttpStatus.NOT_ACCEPTABLE);
        }
    }
}
