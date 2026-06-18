package com.gymtracker.gymtracker.service;

import com.gymtracker.gymtracker.model.ExerciseCatalog;
import com.gymtracker.gymtracker.repository.ExerciseCatalogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ExerciseCatalogService {

    @Autowired
    private ExerciseCatalogRepository exerciseCatalogRepository;

    public List<ExerciseCatalog> getAllExerciseCatalogs() {
        return exerciseCatalogRepository.findAll();
    }

    public ExerciseCatalog getExerciseCatalogById(Long id){
        return exerciseCatalogRepository.findById(id).orElseThrow();
    }

    public void createExerciseCatalog(ExerciseCatalog exerciseCatalog){
        exerciseCatalogRepository.save(exerciseCatalog);
    }

    public void deleteExerciseCatalog(Long id){
        exerciseCatalogRepository.deleteById(id);
    }
}
