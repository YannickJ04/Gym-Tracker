package com.gymtracker.gymtracker.service;

import com.gymtracker.gymtracker.model.ExerciseApiResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;


@Service
public class ExerciseApiService {

    @Value("${api.ninjas.key}")
    private String apiKey;

    public List<ExerciseApiResponse> searchExercises(String name){
        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        headers.set("X-Api-Key", apiKey);
        HttpEntity<String> entity = new HttpEntity<>(headers);

        ResponseEntity<ExerciseApiResponse[]> response = restTemplate.exchange(
                "https://api.api-ninjas.com/v1/exercises?name=" + name,
                HttpMethod.GET,
                entity,
                ExerciseApiResponse[].class
        );

        return Arrays.asList(response.getBody());
    }

   }

