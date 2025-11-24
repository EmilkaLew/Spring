package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.example.demo.model.Person;
import com.example.demo.service.PersonService;

@Controller
@RequestMapping("/people")
public class WebPersonController {

    private final PersonService personService;

    public WebPersonController(PersonService personService) {
        this.personService = personService;
    }

    // lista osób
    @GetMapping
    public String listPeople(Model model) {
        model.addAttribute("people", personService.getPeople());
        return "people";
    }

    // szczegóły jednej osoby
    @GetMapping("/{index}")
    public String showPerson(@PathVariable int index, Model model) {
        var personOpt = personService.getPerson(index);
        if (personOpt.isEmpty()) {
            return "redirect:/people";
        }
        model.addAttribute("person", personOpt.get());
        model.addAttribute("index", index);
        return "person";
    }

    // formularz dodawania osoby
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("person", new Person());
        return "add-person";
    }

    // obsługa POST z formularza
    @PostMapping
    public String addPerson(@ModelAttribute Person person) {
        personService.addPerson(person);
        return "redirect:/people";
    }
}

