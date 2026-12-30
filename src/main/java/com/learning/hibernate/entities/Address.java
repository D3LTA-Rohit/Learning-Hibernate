package com.learning.hibernate.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Lob;
import jakarta.persistence.Transient;
import java.time.LocalDate;
import java.util.Date;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;

@Entity(name = "student's address")
public class Address {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "addressId")
    private int id;

    @Column(length = 100)
    private String street;

    @Column(length = 100)
    private String city;

    private boolean isOpen;

    @Temporal(TemporalType.TIMESTAMP)
    private Date date;

    private LocalDate dob;

    @Lob
    private byte[] image;

    @Transient
    private float x;

    public void setId(int id) {
        this.id = id;
    }

    public void setStreet(String street) {
        this.street = street;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public void setIsOpen(boolean isOpen) {
        this.isOpen = isOpen;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public void setDob(LocalDate dob) {
        this.dob = dob;
    }

    public void setImage(byte[] image) {
        this.image = image;
    }

    public void setX(float x) {
        this.x = x;
    }

    public int getId() {
        return id;
    }

    public String getStreet() {
        return street;
    }

    public String getCity() {
        return city;
    }

    public boolean isIsOpen() {
        return isOpen;
    }

    public Date getDate() {
        return date;
    }

    public LocalDate getDob() {
        return dob;
    }

    public byte[] getImage() {
        return image;
    }

    public float getX() {
        return x;
    }

    @Override
    public String toString() {
        return "Address{" + "id=" + id + ", street=" + street + ", city=" + city + ", isOpen=" + isOpen + ", date=" + date + ", dob=" + dob + ", image=" + image + ", x=" + x + '}';
    }    
}
