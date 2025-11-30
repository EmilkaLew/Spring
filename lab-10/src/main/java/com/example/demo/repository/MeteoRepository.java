package com.example.demo.repository;

import com.example.demo.model.Location;
import com.example.demo.model.Meteo;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@RepositoryRestResource(path = "meteos", collectionResourceRel = "meteos")
public interface MeteoRepository extends JpaRepository<Meteo, Long> {

    // dane pogodowe nowsze/równe podanej dacie i dla wybranej lokalizacji
    Page<Meteo> findByDateGreaterThanEqualAndLocation(
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date,
            Location location,
            Pageable pageable
    );
}

