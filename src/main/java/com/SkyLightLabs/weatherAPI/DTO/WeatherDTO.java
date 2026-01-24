package com.SkyLightLabs.weatherAPI.DTO;

import java.io.Serializable;

public class WeatherDTO implements Serializable{
    private String location;
    private double temperature;
    private double feelsLike;
    private String condition;
    private int humidity;
    private double windSpeed;
    private Integer pressure;
    private Integer visibility;
    private Integer cloudCoverage;
    public WeatherDTO(String location, double temperature, double feelsLike, String condition, int humidity,
            double windSpeed, Integer pressure, Integer visibility, Integer cloudCoverage) {
        this.location = location;
        this.temperature = temperature;
        this.feelsLike = feelsLike;
        this.condition = condition;
        this.humidity = humidity;
        this.windSpeed = windSpeed;
        this.pressure = pressure;
        this.visibility = visibility;
        this.cloudCoverage = cloudCoverage;
    }
    public String getLocation() {
        return location;
    }
    public void setLocation(String location) {
        this.location = location;
    }
    public double getTemperature() {
        return temperature;
    }
    public void setTemperature(double temperature) {
        this.temperature = temperature;
    }
    public double getFeelsLike() {
        return feelsLike;
    }
    public void setFeelsLike(double feelsLike) {
        this.feelsLike = feelsLike;
    }
    public String getCondition() {
        return condition;
    }
    public void setCondition(String condition) {
        this.condition = condition;
    }
    public int getHumidity() {
        return humidity;
    }
    public void setHumidity(int humidity) {
        this.humidity = humidity;
    }
    public double getWindSpeed() {
        return windSpeed;
    }
    public void setWindSpeed(double windSpeed) {
        this.windSpeed = windSpeed;
    }
    public Integer getPressure() {
        return pressure;
    }
    public void setPressure(Integer pressure) {
        this.pressure = pressure;
    }
    public Integer getVisibility() {
        return visibility;
    }
    public void setVisibility(Integer visibility) {
        this.visibility = visibility;
    }
    public Integer getCloudCoverage() {
        return cloudCoverage;
    }
    public void setCloudCoverage(Integer cloudCoverage) {
        this.cloudCoverage = cloudCoverage;
    }
}
