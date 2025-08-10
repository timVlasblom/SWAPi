package com.qnh.qforce.api.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.qnh.qforce.domain.Person;
import com.qnh.qforce.service.PersonService;
import com.qnh.qforce.service.PersonServiceImp;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/person")
public class PersonController {

    ObjectMapper objectMapper = new ObjectMapper();
    private PersonService personService;

    @Autowired
    public PersonController(PersonService personService) {
        this.personService = personService;
    }

    @GetMapping(params = "id")
    public String getPerson(@RequestParam Integer id) throws JsonProcessingException {
        objectMapper.setPropertyNamingStrategy(PropertyNamingStrategies.SNAKE_CASE);

        Optional<Person> p = personService.get(id);
        Person person = p.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Person not found"));

        return objectMapper.writeValueAsString(person);
    }

    @GetMapping(params = "query")
    public String getPerson(@RequestParam String query) throws JsonProcessingException {
        objectMapper.setPropertyNamingStrategy(PropertyNamingStrategies.SNAKE_CASE);
        List<Person> persons = personService.search(query);

        if (persons.isEmpty())
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Person not found");

        return objectMapper.writeValueAsString(persons);
    }
}
