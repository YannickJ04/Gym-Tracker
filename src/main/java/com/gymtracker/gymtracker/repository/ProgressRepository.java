package com.gymtracker.gymtracker.repository;

import com.gymtracker.gymtracker.model.Progress;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProgressRepository extends JpaRepository<Progress, Long> {

}
