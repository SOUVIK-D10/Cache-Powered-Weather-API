package com.SkyLightLabs.weatherAPI.Model;

import org.springframework.stereotype.Component;
@Component
public class Weather {

    private Request request;
    public Location location;
    public Current current;


    public Request getRequest() {
        return request;
    }

    public void setRequest(Request request) {
        this.request = request;
    }

    public Location getLocation() {
        return location;
    }

    public void setLocation(Location location) {
        this.location = location;
    }

    public Current getCurrent() {
        return current;
    }

    public void setCurrent(Current current) {
        this.current = current;
    }

}
