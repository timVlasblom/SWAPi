package com.qnh.qforce.domain;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.qnh.qforce.service.IntegerDeserializeService;

import java.time.LocalDate;

public class MovieImp implements Movie {

    private String url;
    private String title;
    @JsonDeserialize(using = IntegerDeserializeService.class)
    private int episode;
    private String director;
    private LocalDate releaseDate;



    @Override
    public String getTitle() {
        return title;
    }

    @Override
    public Integer getEpisode() {
        return episode;
    }

    @Override
    public String getDirector() {
        return director;
    }

    @Override
    public LocalDate getReleaseDate() {
        return releaseDate;
    }

    public String getUrl() {
        return url;
    }
}
