package com.learning.hibernate.entities.mapping;

import jakarta.persistence.*;

import java.util.List;

@Entity
public class Person {
    @Id
    private int aadhaarNo;
    @Column(length = 50)
    private String name;
    private int age;
    
    @OneToMany(mappedBy = "person", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<BankAccount> account;

    public Person() {
    }

    public Person(int aadhaarNo, String name, int age, List<BankAccount> account) {
        this.aadhaarNo = aadhaarNo;
        this.name = name;
        this.age = age;
        this.account = account;
    }

    public int getAadhaarNo() {
        return aadhaarNo;
    }

    public void setAadhaarNo(int aadhaarNo) {
        this.aadhaarNo = aadhaarNo;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public List<BankAccount> getAccount() {
        return account;
    }

    public void setAccount(List<BankAccount> account) {
        this.account = account;
    }

    @Override
    public String toString() {
        return "Person{"
                + "\n   aadhaarNo=" + aadhaarNo
                + "\n   name=" + name
                + "\n   age=" + age
                + "\n   account=" + account
                + "\n}";
    }

}
