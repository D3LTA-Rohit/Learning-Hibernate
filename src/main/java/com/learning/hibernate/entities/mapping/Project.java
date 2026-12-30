package com.learning.hibernate.entities.mapping;

import jakarta.persistence.*;

import java.util.List;

@Entity
public class Project {
    @Id
    private int projectId;

    @Column(name = "projectName",length = 50)
    private String name;

    @ManyToMany(mappedBy = "projects")
    private List<Employee> employees;

    public Project() {

    }

    public Project(String name, int projectId) {
        this.name = name;
        this.projectId = projectId;
    }

    public Project(int projectId, String name, List<Employee> employees) {
        this.projectId = projectId;
        this.name = name;
        this.employees = employees;
    }


    public int getProjectId() {
        return projectId;
    }

    public void setProjectId(int projectId) {
        this.projectId = projectId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public void setEmployees(List<Employee> employees) {
        this.employees = employees;
    }

    @Override
    public String toString() {
        return "Project{" +
                "\n projectId=" + projectId +
                "\n name='" + name + '\'' +
                "\n}";
    }
}
