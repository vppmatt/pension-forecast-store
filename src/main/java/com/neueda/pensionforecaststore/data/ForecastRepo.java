package com.neueda.pensionforecaststore.data;

import com.neueda.pensionforecaststore.Model.Forecast;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface ForecastRepo extends JpaRepository<Forecast, UUID> {
}
