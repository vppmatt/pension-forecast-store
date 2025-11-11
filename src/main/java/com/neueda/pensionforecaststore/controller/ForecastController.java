package com.neueda.pensionforecaststore.controller;

import com.neueda.pensionforecaststore.Model.Forecast;
import com.neueda.pensionforecaststore.service.ForecastService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.UUID;

@RestController
@CrossOrigin
@RequestMapping("/api/forecast")
public class ForecastController {

    @Autowired
    ForecastService forecastService;

    @PostMapping
    public Map<String,String> saveForecast(@RequestBody Forecast forecast) {
        return Map.of("reference", forecastService.saveForecast(forecast).toString());
    }

    @GetMapping("/{id}")
    public Forecast getForecast(@PathVariable UUID id) {
        return forecastService.getForecast(id);
    }

}
