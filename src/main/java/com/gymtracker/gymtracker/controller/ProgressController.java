package com.gymtracker.gymtracker.controller;

import com.gymtracker.gymtracker.model.Progress;
import com.gymtracker.gymtracker.service.ProgressService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/progress")
public class ProgressController {

    @Autowired
    private ProgressService progressService;

    @GetMapping
    public List<Progress> getAllProgresses() {
        return progressService.getAllProgresses();
    }

    @GetMapping("/{id}")
    public Progress getProgressById(@PathVariable Long id){
        return progressService.getProgressById(id);
    }

    @PostMapping
    public void createProgress(@RequestBody Progress progress){
        progressService.createProgress(progress);
    }

    @DeleteMapping("/{id}")
    public void deleteProgress(@PathVariable Long id){
        progressService.deleteProgress(id);
    }

}
