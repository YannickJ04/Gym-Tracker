package com.gymtracker.gymtracker.controller;

import com.gymtracker.gymtracker.model.WorkoutExercise;
import com.gymtracker.gymtracker.service.WorkoutExerciseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/workout-exercises")
public class WorkoutExerciseController {

    @Autowired
    private WorkoutExerciseService workoutExerciseService;

    @GetMapping
    public List<WorkoutExercise> getAllWorkoutExercises() {
        return workoutExerciseService.getAllWorkoutExercises();
    }

    @GetMapping("/{id}")
    public WorkoutExercise getWorkoutExerciseById(@PathVariable Long id){
        return workoutExerciseService.getWorkoutExerciseById(id);
    }

    @PostMapping
    public void createWorkoutExercise(@RequestBody WorkoutExercise workoutExercise){
        workoutExerciseService.createWorkoutExercise(workoutExercise);
    }

    @DeleteMapping("/{id}")
    public void deleteWorkoutExercise(@PathVariable Long id){
        workoutExerciseService.deleteWorkoutExercise(id);
    }
}
