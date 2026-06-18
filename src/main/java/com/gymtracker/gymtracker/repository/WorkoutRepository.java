package com.gymtracker.gymtracker.repository;

import com.gymtracker.gymtracker.model.Workout;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WorkoutRepository extends JpaRepository<Workout, Long> {

}
