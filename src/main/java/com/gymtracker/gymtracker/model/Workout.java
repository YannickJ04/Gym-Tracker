package com.gymtracker.gymtracker.model;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name="workouts")
public class Workout {

    @Id @GeneratedValue
    private Long id;
    private LocalDate date;
    @ManyToOne
    private User user;
    @ManyToOne
    private WorkoutTemplate template;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public WorkoutTemplate getTemplate() {
        return template;
    }

    public void setTemplate(WorkoutTemplate template) {
        this.template = template;
    }
}
