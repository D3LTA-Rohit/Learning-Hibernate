package com.learning.hibernate.entities.mapping;

import jakarta.persistence.*;

import java.util.List;

@Entity
public class Employee {

    @Id
    private int empId;

    @Column(name = "empName",length = 20)
    private String name;

    @ManyToMany(cascade = CascadeType.ALL)
    @JoinTable(name = "EmployeeProjectJunction",
            joinColumns = {
                @JoinColumn(name = "emp_id")
            },
            inverseJoinColumns = {
                @JoinColumn(name = "project_id")
            }
    )
    private List<Project> projects;

    public Employee() {

    }

    public Employee(int empId, String name) {
        this.empId = empId;
        this.name = name;
    }

    public Employee(int empId, List<Project> projects, String name) {
        this.empId = empId;
        this.projects = projects;
        this.name = name;
    }

    public int getEmpId() {
        return empId;
    }

    public void setEmpId(int empId) {
        this.empId = empId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Project> getProjects() {
        return projects;
    }

    public void setProjects(List<Project> projects) {
        this.projects = projects;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "\n empId=" + empId +
                "\n name='" + name + '\'' +
                "\n projects=" + projects +
                "\n}";
    }
}
