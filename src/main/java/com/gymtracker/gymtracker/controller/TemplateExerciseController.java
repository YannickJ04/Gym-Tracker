package com.gymtracker.gymtracker.controller;

import com.gymtracker.gymtracker.model.TemplateExercise;
import com.gymtracker.gymtracker.service.TemplateExerciseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/template-exercises")
public class TemplateExerciseController {

    @Autowired
    private TemplateExerciseService templateExerciseService;

    @GetMapping
    public List<TemplateExercise> getAllTemplateExercises() {
        return templateExerciseService.getAllTemplateExercises();
    }

    @GetMapping("/{id}")
    public TemplateExercise getTemplateExerciseById(@PathVariable Long id){
        return templateExerciseService.getTemplateExerciseById(id);
    }

    @PostMapping
    public void createTemplateExercise(@RequestBody TemplateExercise templateExercise){
        templateExerciseService.createTemplateExercise(templateExercise);
    }

    @DeleteMapping
    public void deleteTemplateExercise(@PathVariable Long id){
        templateExerciseService.deleteTemplateExercise(id);
    }
}
