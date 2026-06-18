package com.gymtracker.gymtracker.controller;

import com.gymtracker.gymtracker.model.ExerciseCatalog;
import com.gymtracker.gymtracker.service.ExerciseCatalogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/exercise-catalog")
public class ExerciseCatalogController {

    @Autowired
    private ExerciseCatalogService exerciseCatalogService;

    @GetMapping
    public List<ExerciseCatalog> getAllExerciseCatalogs() {
        return exerciseCatalogService.getAllExerciseCatalogs();
    }

    @GetMapping("/{id}")
    public ExerciseCatalog getExerciseCatalogById(@PathVariable Long id){
        return exerciseCatalogService.getExerciseCatalogById(id);
    }

    @PostMapping
    public void createExerciseCatalog(@RequestBody ExerciseCatalog exerciseCatalog){
        exerciseCatalogService.createExerciseCatalog(exerciseCatalog);
    }

    @DeleteMapping("/{id}")
    public void deleteExerciseCatalog(@PathVariable Long id){
        exerciseCatalogService.deleteExerciseCatalog(id);
    }
}
