package com.pokemon.endpoint;

import com.pokemon.ws.*;
import com.pokemon.dto.LocationEncounterDTO;
import com.pokemon.dto.PokemonDTO;
import com.pokemon.service.PokeApiService;
import com.pokemon.service.RequestLogService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Endpoint
public class PokemonEndpoint {

    private static final String NAMESPACE_URI = "http://pokemon.com/ws";

    private final PokeApiService pokeApiService;
    private final RequestLogService requestLogService;

    public PokemonEndpoint(PokeApiService pokeApiService, RequestLogService requestLogService) {
        this.pokeApiService = pokeApiService;
        this.requestLogService = requestLogService;
    }

    private String getCurrentIp() {
        try {
            HttpServletRequest request = ((ServletRequestAttributes) Objects.requireNonNull(RequestContextHolder.getRequestAttributes())).getRequest();
            // Esto es un intento simple, para entornos de producción se usaría un enfoque más robusto (Proxies, etc.)
            return request.getRemoteAddr();
        } catch (Exception e) {
            return "UNKNOWN_IP";
        }
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "getAbilitiesRequest")
    @ResponsePayload
    public GetAbilitiesResponse getAbilities(@RequestPayload GetAbilitiesRequest request) {
        String pokemonName = request.getPokemon();
        String ip = getCurrentIp();
        requestLogService.logRequest(ip, "getAbilities", pokemonName);

        GetAbilitiesResponse response = new GetAbilitiesResponse();
        try {
            PokemonDTO pokemon = pokeApiService.getPokemon(pokemonName);
            List<String> abilities = pokemon.getAbilities().stream()
                    .map(a -> a.getAbility().getName())
                    .collect(Collectors.toList());
            response.getAbility().addAll(abilities);
        } catch (Exception e) {
            // Manejo básico de errores (ej. Pokémon no encontrado)
            response.getAbility().add("Error: Could not retrieve abilities for " + pokemonName);
        }
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "getBaseExperienceRequest")
    @ResponsePayload
    public GetBaseExperienceResponse getBaseExperience(@RequestPayload GetBaseExperienceRequest request) {
        String pokemonName = request.getPokemon();
        String ip = getCurrentIp();
        requestLogService.logRequest(ip, "getBaseExperience", pokemonName);

        GetBaseExperienceResponse response = new GetBaseExperienceResponse();
        try {
            PokemonDTO pokemon = pokeApiService.getPokemon(pokemonName);
            response.setBaseExperience(pokemon.getBaseExperience());
        } catch (Exception e) {
            // Asigna 0 o un valor de error si no se encuentra
            response.setBaseExperience(0);
        }
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "getHeldItemsRequest")
    @ResponsePayload
    public GetHeldItemsResponse getHeldItems(@RequestPayload GetHeldItemsRequest request) {
        String pokemonName = request.getPokemon();
        String ip = getCurrentIp();
        requestLogService.logRequest(ip, "getHeldItems", pokemonName);

        GetHeldItemsResponse response = new GetHeldItemsResponse();
        try {
            PokemonDTO pokemon = pokeApiService.getPokemon(pokemonName);
            List<String> items = pokemon.getHeldItems().stream()
                    .map(h -> h.getItem().getName())
                    .collect(Collectors.toList());
            response.getItem().addAll(items);
        } catch (Exception e) {
            response.getItem().add("Error: Could not retrieve held items for " + pokemonName);
        }
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "getIdRequest")
    @ResponsePayload
    public GetIdResponse getId(@RequestPayload GetIdRequest request) {
        String pokemonName = request.getPokemon();
        String ip = getCurrentIp();
        requestLogService.logRequest(ip, "getId", pokemonName);

        GetIdResponse response = new GetIdResponse();
        try {
            PokemonDTO pokemon = pokeApiService.getPokemon(pokemonName);
            response.setId(pokemon.getId());
        } catch (Exception e) {
            response.setId(0);
        }
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "getNameRequest")
    @ResponsePayload
    public GetNameResponse getName(@RequestPayload GetNameRequest request) {
        String pokemonName = request.getPokemon();
        String ip = getCurrentIp();
        requestLogService.logRequest(ip, "getName", pokemonName);

        GetNameResponse response = new GetNameResponse();
        try {
            PokemonDTO pokemon = pokeApiService.getPokemon(pokemonName);
            response.setName(pokemon.getName());
        } catch (Exception e) {
            response.setName("Error: Could not retrieve name for " + pokemonName);
        }
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "getLocationAreaEncountersRequest")
    @ResponsePayload
    public GetLocationAreaEncountersResponse getLocationAreaEncounters(@RequestPayload GetLocationAreaEncountersRequest request) {
        String pokemonName = request.getPokemon();
        String ip = getCurrentIp();
        requestLogService.logRequest(ip, "getLocationAreaEncounters", pokemonName);

        GetLocationAreaEncountersResponse response = new GetLocationAreaEncountersResponse();
        try {
            List<LocationEncounterDTO> encounters = pokeApiService.getLocationEncounters(pokemonName);
            List<String> locations = encounters.stream()
                    .map(e -> e.getLocationArea().getName())
                    .collect(Collectors.toList());
            response.getLocation().addAll(locations);
        } catch (Exception e) {
            response.getLocation().add("Error: Could not retrieve location encounters for " + pokemonName);
        }
        return response;
    }
}