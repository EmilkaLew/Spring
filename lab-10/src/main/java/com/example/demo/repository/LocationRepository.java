package com.example.demo.repository;

import com.example.demo.model.Location;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import java.util.Optional;

@RepositoryRestResource(path = "locations", collectionResourceRel = "locations")
public interface LocationRepository extends JpaRepository<Location, Long> {

    // wyszukiwanie lokalizacji wg kodu kraju, wyniki stronicowane
    Page<Location> findByCountryCodeIgnoreCase(String countryCode, Pageable pageable);

    // pojedyncza lokalizacja wg nazwy miasta
    Optional<Location> findByCityIgnoreCase(String city);
}

