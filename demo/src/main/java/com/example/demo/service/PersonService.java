package com.example.demo.service;

import jakarta.annotation.PostConstruct;
import org.springframework.context.annotation.Scope;
import org.springframework.context.annotation.ScopedProxyMode;
import org.springframework.stereotype.Service;
import com.example.demo.model.Person;
import org.springframework.web.context.WebApplicationContext;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@Scope(value = WebApplicationContext.SCOPE_SESSION, proxyMode = ScopedProxyMode.TARGET_CLASS)
public class PersonService {

    private List<Person> people;

    @PostConstruct
    public void init() {
        people = new ArrayList<>();
        people.add(new Person("Jan", "Kowalski"));
        people.add(new Person("Anna", "Nowak"));
    }

    public List<Person> getPeople() {
        return people;
    }

    public Optional<Person> getPerson(int index) {
        if (index < 0 || index >= people.size()) {
            return Optional.empty();
        }
        return Optional.of(people.get(index));
    }

    public void addPerson(Person person) {
        people.add(person);
    }

    public boolean setPerson(int index, Person updated) {
        if (index < 0 || index >= people.size()) {
            return false;
        }
        people.set(index, updated);
        return true;
    }

    public boolean removePerson(int index) {
        if (index < 0 || index >= people.size()) {
            return false;
        }
        people.remove(index);
        return true;
    }
}

