package com.pokemon.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class LocationEncounterDTO {

    @JsonProperty("location_area")
    private LocationArea locationArea;

    @Data
    public static class LocationArea {
        private String name;
        private String url;
    }
}