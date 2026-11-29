package com.example.demo.controller;


import com.example.demo.model.Person;
import com.example.demo.service.PersonService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class PersonController {
    private final PersonService personService;

    public PersonController(PersonService personService) {
        this.personService = personService;
    }

    @GetMapping("/people")
    public String listPeople(Model model) {
        model.addAttribute("people", personService.getPeople());
        return "people/list";
    }

    @GetMapping("/people/new")
    public String newPerson(Model model) {
        model.addAttribute("person", new Person());
        return "people/form";
    }

    @PostMapping("/people")
    public String addPerson(@ModelAttribute Person person) {
        personService.addPerson(person);
        return "redirect:/people";
    }

    @GetMapping("/people/{id}")
    public String showPerson(@PathVariable int id, Model model) {
        model.addAttribute("person", personService.getPerson(id));
        return "people/detail";
    }
}
