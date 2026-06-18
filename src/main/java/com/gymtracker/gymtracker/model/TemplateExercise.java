package com.gymtracker.gymtracker.model;

import jakarta.persistence.*;

@Entity
@Table(name="template_exercises")
public class TemplateExercise {

    @ManyToOne
    private WorkoutTemplate template;
    @ManyToOne
    private ExerciseCatalog catalog;
    @Id @GeneratedValue
    private Long id;
    private int seriesNumber;
    private int repetitions;
    private double weight;

    public WorkoutTemplate getTemplate() {
        return template;
    }

    public void setTemplate(WorkoutTemplate template) {
        this.template = template;
    }

    public ExerciseCatalog getCatalog() {
        return catalog;
    }

    public void setCatalog(ExerciseCatalog catalog) {
        this.catalog = catalog;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public int getSeriesNumber() {
        return seriesNumber;
    }

    public void setSeriesNumber(int seriesNumber) {
        this.seriesNumber = seriesNumber;
    }

    public int getRepetitions() {
        return repetitions;
    }

    public void setRepetitions(int repetitions) {
        this.repetitions = repetitions;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }
}

