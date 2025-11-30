package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import com.example.demo.model.Location;
import com.example.demo.model.Meteo;
import com.example.demo.repository.LocationRepository;
import com.example.demo.repository.MeteoRepository;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}
    @Bean
    public org.springframework.boot.CommandLineRunner dataLoader(
            LocationRepository locationRepository,
            MeteoRepository meteoRepository
    ) {
        return args -> {
            // Lokalizacje
            Location warsaw = new Location("Warszawa", "PL");
            Location berlin = new Location("Berlin", "DE");

            locationRepository.saveAll(Arrays.asList(warsaw, berlin));

            // Dane pogodowe
            Meteo m1 = new Meteo(LocalDate.now().minusDays(1), 5.0, 0.0, 1.0, warsaw);
            Meteo m2 = new Meteo(LocalDate.now(), 6.0, 1.0, 0.0, warsaw);
            Meteo m3 = new Meteo(LocalDate.now(), 8.0, 2.0, 0.5, berlin);

            meteoRepository.saveAll(List.of(m1, m2, m3));
        };
    }
}

