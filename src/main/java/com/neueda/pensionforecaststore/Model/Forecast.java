package com.neueda.pensionforecaststore.Model;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

import java.util.Map;
import java.util.UUID;

@Entity
public class Forecast {

    @Id
    private UUID id;
    private String data;
    public Map<String,Object> getData() throws JsonProcessingException {
        return new ObjectMapper().readValue(data, Map.class);
    }
    public void setData(Map<String,Object> data) throws JsonProcessingException {
        this.data = new ObjectMapper().writeValueAsString(data);
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }
}
