package com.pokemon.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "request_logs")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RequestLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "ip_origin", nullable = false)
    private String ipOrigin;

    @Column(name = "request_date", nullable = false)
    private LocalDateTime requestDate;

    @Column(name = "method_executed", nullable = false)
    private String methodExecuted;

    @Column(name = "pokemon_name")
    private String pokemonName;
}