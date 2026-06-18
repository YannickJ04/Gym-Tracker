package com.gymtracker.gymtracker.model;

import jakarta.persistence.*;

@Entity
@Table(name="workout_template")
public class WorkoutTemplate {

    @ManyToOne
    private User user;
    @Id @GeneratedValue
    private Long id;
    private String templateName;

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

    public String getTemplateName() {
        return templateName;
    }

    public void setTemplateName(String templateName) {
        this.templateName = templateName;
    }
}
