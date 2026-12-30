package com.learning.hibernate;

import com.learning.hibernate.entities.Address;
import com.learning.hibernate.entities.Certificate;

import com.learning.hibernate.entities.Student;
import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.LocalDate;
import java.util.Date;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Insert {

    private static final SessionFactory factory;

    static {
        Configuration configuration = new Configuration()
                .configure("hibernate.cfg.xml");
        factory = configuration.buildSessionFactory();
    }

    public static void main(String[] args) {

        //To understand inserting and fetching data
        Student[] students = {new Student(12, "John", "Delhi", new Certificate("Spring", "6 Months")),
            new Student(13, "Steve", "Mumbai", new Certificate("Hibernate", "2 Months")),
            new Student(14, "Sarah", "Delhi", new Certificate("Spring Boot", "3 Months")),
            new Student(15, "Sharon", "Jaipur", new Certificate("Core Java", "6 Months"))
        };

        Address address = new Address();
        address.setCity("Delhi");
        address.setDate(new Date());
        address.setDob(LocalDate.of(1995, 12, 19));
        address.setIsOpen(false);
        address.setStreet("bleecker");

        try (BufferedInputStream input = new BufferedInputStream(new FileInputStream("/home/rohit/NetBeans Workspace/Hibernate/src/main/resources/batman-bike2.jpg"))) {
            byte[] imageData = input.readAllBytes();
            address.setImage(imageData);
        } catch (IOException ex) {
            System.getLogger(App.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }

        Transaction transaction = null;

        //feeding data to database
        try (Session session = factory.openSession()) {
            transaction = session.beginTransaction();

            for (Student student : students) {
                session.persist(student);
            }
            //session.persist(address);

            transaction.commit();
        } catch (Exception ex) {
            if (transaction != null) {
                try {
                    transaction.rollback();
                } catch (Exception e) {
                    System.out.println("Not able to rollback: " + e.getMessage());
                }
            }
            System.out.println("Exception: " + ex);
        } finally {
            factory.close();
        }
    }
}
