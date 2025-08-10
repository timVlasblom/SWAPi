package com.qnh.qforce.service;


import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.qnh.qforce.domain.ApiRequest;
import com.qnh.qforce.domain.Person;
import com.qnh.qforce.domain.PersonImp;
import com.qnh.qforce.repository.ApiRequestRepository;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class PersonServiceImp implements PersonService {

    HttpClient client = HttpClient.newHttpClient();
    ObjectMapper objectMapper = new ObjectMapper();
    private final ApiRequestRepository apiRequestRepository;

    private List<PersonImp> people;

    public PersonServiceImp(ApiRequestRepository apiRequestRepository) {
        this.apiRequestRepository = apiRequestRepository;
    }

    public List<Person> search(String query){
        if (people == null)
            GetPeople();

        List<Person> persons = new ArrayList<>();

        for  (Person p : people) {
            if (p.getName().toLowerCase().contains(query.toLowerCase())){
                persons.add(p);
            }
        }
        if (!persons.isEmpty())
            LogQueries(query);

        return  persons;
    }

    @Override
    public Optional<Person> get(long id) {
        if (people == null)
            GetPeople();


        for (Person person : people) {
            if (person.getId() == (int)id) {
                LogQueries(Long.toString(id));
                return Optional.of(person);
            }
        }
        return Optional.empty();
    }

    void GetPeople(){
        objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
        objectMapper.configure(DeserializationFeature.READ_ENUMS_USING_TO_STRING, true);
        HttpRequest request = null;
        try {
            request = HttpRequest.newBuilder()
                    .uri(new URI("https://swapi.info/api/people"))
                    .GET()
                    .build();

            HttpResponse<String> postResponse = null;
            postResponse = client.send(request, HttpResponse.BodyHandlers.ofString());
            String body = postResponse.body();

            people = objectMapper.readValue(body, new TypeReference<List<PersonImp>>(){});

        } catch (URISyntaxException | InterruptedException | IOException e) {
            throw new RuntimeException(e);
        }
    }

    public ApiRequest LogQueries(String query){
        ApiRequest request = new ApiRequest(null, query);
        return apiRequestRepository.save(request);
    }
}
