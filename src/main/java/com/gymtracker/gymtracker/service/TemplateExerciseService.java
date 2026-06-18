package com.gymtracker.gymtracker.service;

import com.gymtracker.gymtracker.model.TemplateExercise;
import com.gymtracker.gymtracker.repository.TemplateExerciseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TemplateExerciseService {

    @Autowired
    private TemplateExerciseRepository templateExerciseRepository;

    public List<TemplateExercise> getAllTemplateExercises() {
        return templateExerciseRepository.findAll();
    }

    public TemplateExercise getTemplateExerciseById(Long id) {
        return templateExerciseRepository.findById(id).orElseThrow();
    }

    public void createTemplateExercise(TemplateExercise templateExercise) {
        templateExerciseRepository.save(templateExercise);
    }

    public void deleteTemplateExercise(Long id) {
        templateExerciseRepository.deleteById(id);
    }
}