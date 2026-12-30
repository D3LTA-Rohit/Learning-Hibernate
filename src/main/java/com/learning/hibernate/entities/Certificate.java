package com.learning.hibernate.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
public class Certificate {

    @Column(length = 100)
    private String course;
    private String duration;

    public Certificate() {
    }

    public Certificate(String course, String duration) {
        this.course = course;
        this.duration = duration;
    }

    public String getCourse() {
        return course;
    }

    public String getDuration() {
        return duration;
    }

    @Override
    public String toString() {
        return "Certificate{" + "course=" + course + ", duration=" + duration + '}';
    }

}
