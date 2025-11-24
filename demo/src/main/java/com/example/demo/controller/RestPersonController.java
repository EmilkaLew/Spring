package com.example.demo.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.demo.model.Person;
import com.example.demo.service.PersonService;

import java.util.List;

@RestController
@RequestMapping("/api/people")
public class RestPersonController {

    private final PersonService personService;

    public RestPersonController(PersonService personService) {
        this.personService = personService;
    }

    // GET /api/people
    @GetMapping
    public List<Person> getPeople() {
        return personService.getPeople();
    }

    // GET /api/people/{index}
    @GetMapping("/{index}")
    public ResponseEntity<Person> getPerson(@PathVariable int index) {
        return personService.getPerson(index)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // POST /api/people
    @PostMapping
    public ResponseEntity<Person> addPerson(@RequestBody Person person) {
        personService.addPerson(person);
        return new ResponseEntity<>(person, HttpStatus.CREATED);
    }

    // PUT /api/people/{index}
    @PutMapping("/{index}")
    public ResponseEntity<Person> updatePerson(@PathVariable int index,
                                               @RequestBody Person updated) {
        boolean ok = personService.setPerson(index, updated);
        if (!ok) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(updated);
    }

    // DELETE /api/people/{index}
    @DeleteMapping("/{index}")
    public ResponseEntity<Void> deletePerson(@PathVariable int index) {
        boolean ok = personService.removePerson(index);
        if (!ok) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }
}
