package com.pokemon.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import java.util.List;

@Data
public class PokemonDTO {

    private Integer id;
    private String name;

    @JsonProperty("base_experience")
    private Integer baseExperience;

    private List<AbilityWrapper> abilities;

    @JsonProperty("held_items")
    private List<HeldItemWrapper> heldItems;

    @JsonProperty("location_area_encounters")
    private String locationAreaEncounters;

    @Data
    public static class AbilityWrapper {
        private Ability ability;
    }

    @Data
    public static class Ability {
        private String name;
        private String url;
    }

    @Data
    public static class HeldItemWrapper {
        private Item item;
    }

    @Data
    public static class Item {
        private String name;
        private String url;
    }
}