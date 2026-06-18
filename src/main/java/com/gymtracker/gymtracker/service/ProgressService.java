package com.gymtracker.gymtracker.service;

import com.gymtracker.gymtracker.model.Progress;
import com.gymtracker.gymtracker.repository.ProgressRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProgressService {

    @Autowired
    private ProgressRepository progressRepository;

    public List<Progress> getAllProgresses() {
        return progressRepository.findAll();
    }

    public Progress getProgressById(Long id){
        return progressRepository.findById(id).orElseThrow();
    }

    public void createProgress(Progress progress){
        progressRepository.save(progress);
    }

    public void deleteProgress(Long id){
        progressRepository.deleteById(id);
    }

}
