package com.example.demo.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.demo.entity.Persona;
import com.example.demo.repository.PersonaRepository;

@RestController
@RequestMapping("/persone")
public class PersonaController {

    private final PersonaRepository repository;

    public PersonaController(PersonaRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Persona> findAll() {
        return repository.findAll();
    }

    @PostMapping
    public Persona create(@RequestBody Persona persona) {
        return repository.save(persona);
    }
}
