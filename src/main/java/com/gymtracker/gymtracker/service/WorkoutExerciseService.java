package com.gymtracker.gymtracker.service;

import com.gymtracker.gymtracker.model.WorkoutExercise;
import com.gymtracker.gymtracker.repository.WorkoutExerciseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WorkoutExerciseService {

    @Autowired
    private WorkoutExerciseRepository workoutExerciseRepository;

    public List<WorkoutExercise> getAllWorkoutExercises() {
        return workoutExerciseRepository.findAll();
    }

    public WorkoutExercise getWorkoutExerciseById(Long id) {
        return workoutExerciseRepository.findById(id).orElseThrow();
    }

    public void createWorkoutExercise(WorkoutExercise workoutExercise) {
        workoutExerciseRepository.save(workoutExercise);
    }

    public void deleteWorkoutExercise(Long id) {
        workoutExerciseRepository.deleteById(id);
    }
}