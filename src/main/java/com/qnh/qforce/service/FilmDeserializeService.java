package com.qnh.qforce.service;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.type.CollectionType;
import com.fasterxml.jackson.databind.type.TypeFactory;
import com.qnh.qforce.domain.Movie;
import com.qnh.qforce.domain.MovieImp;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class FilmDeserializeService extends JsonDeserializer<List<Movie>> {


    MovieService movieService = new MovieService();
    private static final ObjectMapper mapper = new ObjectMapper();
    private static final CollectionType collectionType =
            TypeFactory.defaultInstance()
                    .constructCollectionType(List.class, String.class);


    private List<MovieImp> movieList = new ArrayList<>();

    @Override
    public List<Movie> deserialize(JsonParser jsonParser, DeserializationContext ctxt) throws IOException {
        JsonNode nodeFilms = jsonParser.getCodec().readTree(jsonParser);
        if (movieList.isEmpty()) {
            movieList = movieService.getMovies();
        }

        if (nodeFilms == null || !nodeFilms.isArray() || !nodeFilms.elements().hasNext()) {
            return null;
        }
        List<String> movies = mapper.readerFor(collectionType).readValue(nodeFilms);

        List<MovieImp> movieImps = new ArrayList<>();

        for (String movie : movies) {
            for (MovieImp movieImp : movieList) {
                if (movie.equals(movieImp.getUrl())) {
                    movieImps.add(movieImp);
                }
            }
        }
        return new ArrayList<>(movieImps);
    }
}