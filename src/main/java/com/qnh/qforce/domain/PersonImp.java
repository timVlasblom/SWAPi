package com.qnh.qforce.domain;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.qnh.qforce.service.FilmDeserializeService;
import com.qnh.qforce.service.IntegerDeserializeService;

import java.util.List;
import java.util.Map;

public class PersonImp implements Person {

    private static long counter = 1;

    private long id;
    private String name;
    private String birthYear;
    private Gender gender;
    @JsonDeserialize(using = IntegerDeserializeService.class)
    private Integer height;
    @JsonDeserialize(using = IntegerDeserializeService.class)
    private Integer weight;
    @JsonProperty("films")
    @JsonDeserialize(using = FilmDeserializeService.class)
    private List<Movie> movies;

    public PersonImp() {
        this.id = counter++;
    }

    @Override
    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    @Override
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String getBirthYear() {
        return birthYear;
    }

    public void setBirthYear(String birthYear) {
        this.birthYear = birthYear;
    }

    @Override
    public Gender getGender() {
        return gender;
    }

    public void setGender(Gender gender) {
        this.gender = gender;
    }

    @Override
    public Integer getHeight() {
        return height;
    }

    public void setHeight(Integer height) {
        this.height = height;
    }

    @Override
    public Integer getWeight() {
        return weight;
    }

    @JsonProperty("mass")
    public void setWeight(Integer weight) {
        this.weight = weight;
    }

    @Override
    public List<Movie> getMovies() {
        return movies;
    }

    @JsonProperty("films")
    public void setMovies(List<Movie> movies) {
        this.movies = movies;
    }

}
