package com.gymtracker.gymtracker.model;

import jakarta.persistence.*;

@Entity
@Table(name="workout_exercise")
public class WorkoutExercise {

    @Id @GeneratedValue
    private Long id;
    @ManyToOne
    private Workout workout;
    @ManyToOne
    private ExerciseCatalog catalog;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Workout getWorkout() {
        return workout;
    }

    public void setWorkout(Workout workout) {
        this.workout = workout;
    }

    public ExerciseCatalog getCatalog() {
        return catalog;
    }

    public void setCatalog(ExerciseCatalog catalog) {
        this.catalog = catalog;
    }
}
