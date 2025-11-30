package com.example.demo.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Location {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String city;        // nazwa miasta
    private String countryCode; // kod kraju

    @OneToMany(mappedBy = "location", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Meteo> meteoData = new ArrayList<>();

    public Location() {
    }

    public Location(String city, String countryCode) {
        this.city = city;
        this.countryCode = countryCode;
    }

    // gettery / settery

    public Long getId() {
        return id;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getCountryCode() {
        return countryCode;
    }

    public void setCountryCode(String countryCode) {
        this.countryCode = countryCode;
    }

    public List<Meteo> getMeteoData() {
        return meteoData;
    }

    public void setMeteoData(List<Meteo> meteoData) {
        this.meteoData = meteoData;
    }
}

