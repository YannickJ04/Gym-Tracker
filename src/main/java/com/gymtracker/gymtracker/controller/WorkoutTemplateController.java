package com.gymtracker.gymtracker.controller;

import com.gymtracker.gymtracker.model.WorkoutTemplate;
import com.gymtracker.gymtracker.service.WorkoutTemplateService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/workout-templates")
public class WorkoutTemplateController {

    @Autowired
    private WorkoutTemplateService workoutTemplateService;

    @GetMapping
    public List<WorkoutTemplate> getAllWorkoutTemplates() {
        return workoutTemplateService.getAllWorkoutTemplates();
    }

    @GetMapping("/{id}")
    public WorkoutTemplate getWorkoutTemplateById(@PathVariable Long id){
        return workoutTemplateService.getWorkoutTemplateById(id);
    }

    @PostMapping
    public void createWorkoutTemplate(@RequestBody WorkoutTemplate workoutTemplate){
        workoutTemplateService.createWorkoutTemplate(workoutTemplate);
    }

    @DeleteMapping("/{id}")
    public void deleteWorkoutTemplate(@PathVariable Long id){
        workoutTemplateService.deleteWorkoutTemplate(id);
    }
}
