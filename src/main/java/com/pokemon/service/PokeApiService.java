package com.pokemon.service;

import com.pokemon.dto.LocationEncounterDTO;
import com.pokemon.dto.PokemonDTO;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.ExchangeStrategies;
import org.springframework.web.reactive.function.client.WebClient;
import java.util.List;

@Service
public class PokeApiService {

    private final WebClient webClient;

    // Límite de 5 MB para el buffer
    private static final int MAX_BUFFER_SIZE = 5 * 1024 * 1024;

    public PokeApiService(WebClient.Builder webClientBuilder) {

        // Configurar las estrategias de intercambio para aumentar el límite del buffer
        final ExchangeStrategies exchangeStrategies = ExchangeStrategies.builder()
                .codecs(configurer -> configurer.defaultCodecs().maxInMemorySize(MAX_BUFFER_SIZE))
                .build();

        this.webClient = webClientBuilder
                .baseUrl("https://pokeapi.co/api/v2")
                .exchangeStrategies(exchangeStrategies) // Aplicar las nuevas estrategias
                .build();
    }

    public PokemonDTO getPokemon(String pokemonName) {
        String normalizedName = pokemonName.toLowerCase();
        String requestUrl = "https://pokeapi.co/api/v2/pokemon/" + normalizedName;
        //System.out.println("DEBUG POKEAPI REQUEST: " + requestUrl);

        return webClient.get()
                .uri("/pokemon/{name}", normalizedName)
                .retrieve()
                .bodyToMono(PokemonDTO.class)
                .block();
    }

    public List<LocationEncounterDTO> getLocationEncounters(String pokemonName) {
        return webClient.get()
                .uri("/pokemon/{name}/encounters", pokemonName.toLowerCase())
                .retrieve()
                .bodyToFlux(LocationEncounterDTO.class)
                .collectList()
                .block();
    }
}