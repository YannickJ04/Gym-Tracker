package com.gymtracker.gymtracker.controller;

import com.gymtracker.gymtracker.model.ExerciseApiResponse;
import com.gymtracker.gymtracker.service.ExerciseApiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/exercise-api")
public class ExerciseApiController {

    @Autowired
    private ExerciseApiService exerciseApiService;

    @GetMapping("/search")
    public List<ExerciseApiResponse> searchExercises(@RequestParam String name){
    return exerciseApiService.searchExercises(name);
    }
}
