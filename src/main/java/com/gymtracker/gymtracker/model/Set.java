package com.gymtracker.gymtracker.model;

import jakarta.persistence.*;

@Entity
@Table(name="sets")
public class Set {

    @Id @GeneratedValue
    private Long id;
    private int reps;
    private double weight;
    @ManyToOne
    private WorkoutExercise exercise;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public int getReps() {
        return reps;
    }

    public void setReps(int reps) {
        this.reps = reps;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public WorkoutExercise getExercise() {
        return exercise;
    }

    public void setExercise(WorkoutExercise exercise) {
        this.exercise = exercise;
    }
}
