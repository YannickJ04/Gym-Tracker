package com.gymtracker.gymtracker.service;

import com.gymtracker.gymtracker.model.Set;
import com.gymtracker.gymtracker.repository.SetRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SetService {

    @Autowired
    private SetRepository setRepository;

    public List<Set> getAllSet() {
        return setRepository.findAll();
    }

    public Set getSetById(Long id){
        return setRepository.findById(id).orElseThrow();
    }

    public void createSet(Set set){
        setRepository.save(set);
    }

    public void deleteSet(Long id){
        setRepository.deleteById(id);
    }
}
