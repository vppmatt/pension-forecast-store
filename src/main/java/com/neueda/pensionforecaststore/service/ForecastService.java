package com.neueda.pensionforecaststore.service;

import com.neueda.pensionforecaststore.Model.Forecast;
import com.neueda.pensionforecaststore.data.ForecastRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class ForecastService {

    @Autowired
    private ForecastRepo forecastRepo;

    public UUID saveForecast(Forecast forecast) {
        forecast.setId(UUID.randomUUID());
        Forecast savedForecast = forecastRepo.save(forecast);
        return savedForecast.getId();
    }

    public Forecast getForecast(UUID id) {
        return forecastRepo.findById(id).orElse(null);
    }
}
