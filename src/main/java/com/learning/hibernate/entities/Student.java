package com.learning.hibernate.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

import jakarta.persistence.Cacheable;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

@Entity
@Table(name = "students",uniqueConstraints = @UniqueConstraint(columnNames = "name"))
@Cacheable  //Entity set for caching
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
public class Student {

    @Id //Primary Key
    private int id;

    @Column(length = 50)
    private String name;

    @Column(length = 50)
    private String city;
    
    @Embedded
    private Certificate certificate;
    
    public Student() {
        
    }

    public Student(int id, String name, String city, Certificate certificate) {
        this.id = id;
        this.name = name;
        this.city = city;
        this.certificate = certificate;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public Certificate getCertificate() {
        return certificate;
    }

    public void setCertificate(Certificate certificate) {
        this.certificate = certificate;
    }
    
    @Override
    public String toString() {
        return "Student{" + "id=" + id + ", name=" + name + ", city=" + city + ", certificate=" + certificate + '}';
    }
    
}
