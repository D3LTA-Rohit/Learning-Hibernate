package com.learning.hibernate;

import com.learning.hibernate.entities.mapping.Employee;
import com.learning.hibernate.entities.mapping.Project;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import java.util.ArrayList;
import java.util.List;

public class ManyToMany {
    private static final SessionFactory factory;

    static{
        factory = new Configuration()
                .configure("ManyToMany.cfg.xml")
                .buildSessionFactory();
    }

    private static void insert(){

        Employee employee1 = new Employee(100,"Tyler");
        Employee employee2 = new Employee(200,"Victor");
        Employee employee3 = new Employee(300,"Deric");
        Employee employee4 = new Employee(400,"John");

        Project project1 = new Project(5000
                ,"Mayhem"
                , new ArrayList<>(List.of(employee1, employee4)));

        Project project2 = new Project(6000
                ,"Library Management"
                , new ArrayList<>(List.of(employee1, employee3, employee4)));

        Project project3 = new Project(7000
                ,"Server Management"
                , new ArrayList<>(List.of(employee2)));

        employee1.setProjects(new ArrayList<>(List.of(project1, project2)));
        employee2.setProjects(new ArrayList<>(List.of(project3)));
        employee3.setProjects(new ArrayList<>(List.of(project2)));
        employee4.setProjects(new ArrayList<>(List.of(project1, project2)));

        Transaction transaction = null;
        try (Session session = factory.openSession()) {

            transaction = session.beginTransaction();
            session.persist(employee1);
            session.persist(employee2);
            session.persist(employee3);
            session.persist(employee4);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) {
                try {
                    transaction.rollback();
                } catch (Exception ex) {
                    System.out.println("Not able to rollback: " + e.getMessage());
                }
            }
            System.out.println("Exception: " + e.getMessage());
        }
    }

    private static void read(){
        try (Session session = factory.openSession()) {
            Employee employee = session.find(Employee.class,200);
            Project project = session.find(Project.class,6000);

            System.out.println(employee);
            System.out.println(project.getEmployees());

        } catch (Exception e) {
            System.out.println("Exception: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        try {
            insert();
            read();
        }finally {
            factory.close();
        }
    }
}
