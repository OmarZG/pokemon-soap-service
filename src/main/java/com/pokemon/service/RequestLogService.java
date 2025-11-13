package com.pokemon.service;

import com.pokemon.entity.RequestLog;
import com.pokemon.repository.RequestLogRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;

@Service
public class RequestLogService {

    private final RequestLogRepository repository;

    public RequestLogService(RequestLogRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public void logRequest(String ipOrigin, String methodExecuted, String pokemonName) {
        RequestLog log = RequestLog.builder()
                .ipOrigin(ipOrigin)
                .requestDate(LocalDateTime.now())
                .methodExecuted(methodExecuted)
                .pokemonName(pokemonName)
                .build();

        repository.save(log);
    }
}