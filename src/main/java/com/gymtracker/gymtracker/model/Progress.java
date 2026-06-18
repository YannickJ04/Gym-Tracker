package com.gymtracker.gymtracker.model;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name="progress")
public class Progress {

    @ManyToOne
    private User user;
    @Id @GeneratedValue
    private Long id;
    private double weight;
    private LocalDate date;

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }
}
