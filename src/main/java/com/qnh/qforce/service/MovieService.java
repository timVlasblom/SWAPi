package com.qnh.qforce.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.qnh.qforce.domain.Movie;
import com.qnh.qforce.domain.MovieImp;
import com.qnh.qforce.domain.PersonImp;

import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;

public class MovieService {

    HttpClient client = HttpClient.newHttpClient();
    ObjectMapper objectMapper = new ObjectMapper();

    private List<MovieImp> movieList = null;

    void getMovieList(){
        objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
        HttpRequest request = null;
        try {
            request = HttpRequest.newBuilder()
                    .uri(new URI("https://swapi.info/api/films"))
                    .GET()
                    .build();

            HttpResponse<String> postResponse = null;
            postResponse = client.send(request, HttpResponse.BodyHandlers.ofString());
            String body = postResponse.body();
            movieList = objectMapper.readValue(body, new TypeReference<List<MovieImp>>(){});

        } catch (URISyntaxException | InterruptedException | IOException e) {
            throw new RuntimeException(e);
        }
    }

    public List<MovieImp> getMovies(){
        if(movieList == null){
            getMovieList();
        }
        return movieList;
    }
}
