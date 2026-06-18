package com.gymtracker.gymtracker.controller;

import com.gymtracker.gymtracker.model.Workout;
import com.gymtracker.gymtracker.service.WorkoutService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/workouts")
public class WorkoutController {

    @Autowired
    private WorkoutService workoutService;

    @GetMapping
    public List<Workout> getAllWorkouts() {
        return workoutService.getAllWorkouts();
    }

    @GetMapping("/{id}")
    public Workout getWorkoutById(@PathVariable Long id){
        return workoutService.getWorkoutById(id);
    }

    @PostMapping
    public void createWorkout(@RequestBody Workout workout){
        workoutService.createWorkout(workout);
    }

    @DeleteMapping("/{id}")
    public void deleteWorkout(@PathVariable Long id){
        workoutService.deleteWorkout(id);
    }
}
