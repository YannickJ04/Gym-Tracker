package com.gymtracker.gymtracker.controller;

import com.gymtracker.gymtracker.model.Set;
import com.gymtracker.gymtracker.service.SetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/sets")
public class SetController {

    @Autowired
    private SetService setService;

    @GetMapping
    public List<Set> getAllSets() {
        return setService.getAllSet();
    }

    @GetMapping("/{id}")
    public Set getSetById(@PathVariable Long id){
        return setService.getSetById(id);
    }

    @PostMapping
    public void createSet(@RequestBody Set set){
        setService.createSet(set);
    }

    @DeleteMapping
    public void deleteSet(@PathVariable Long id){
        setService.deleteSet(id);
    }
}
