package com.gymtracker.gymtracker.service;

import com.gymtracker.gymtracker.model.WorkoutTemplate;
import com.gymtracker.gymtracker.repository.WorkoutTemplateRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WorkoutTemplateService {

    @Autowired
    private WorkoutTemplateRepository workoutTemplateRepository;

    public List<WorkoutTemplate> getAllWorkoutTemplates() {
        return workoutTemplateRepository.findAll();
    }

    public WorkoutTemplate getWorkoutTemplateById(Long id) {
        return workoutTemplateRepository.findById(id).orElseThrow();
    }

    public void createWorkoutTemplate(WorkoutTemplate workoutTemplate) {
        workoutTemplateRepository.save(workoutTemplate);
    }

    public void deleteWorkoutTemplate(Long id) {
        workoutTemplateRepository.deleteById(id);
    }
}