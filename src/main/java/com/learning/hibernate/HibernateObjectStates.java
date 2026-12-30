package com.learning.hibernate;

import com.learning.hibernate.entities.Certificate;
import com.learning.hibernate.entities.Student;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class HibernateObjectStates {

    private static final SessionFactory factory;

    static {
        factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .buildSessionFactory();
    }

    public static void main(String[] args) {
        // Transient/New State 
        Student student = new Student(15, "Rohit", "Bhiwani",
                new Certificate("Spring Boot", "6 Months"));
                
        Transaction transaction = null;
        try {
            Session session = factory.openSession();
            
            //transaction 1
            transaction = session.beginTransaction();
            
            // Persistent/Managed State (object managed by Hibernate session)
            session.persist(student);
            transaction.commit();
            
            //transaction 2
            transaction = session.beginTransaction();
            student.setCity("Delhi");
            transaction.commit(); //An UPDATE query automatically fired
            
            // Detached State (object no longer managed by Hibernate session)
            session.detach(student);
            
            //transaction 3
            transaction = session.beginTransaction();
            student.setCity("Mumbai");
            transaction.commit(); //No UPDATE query fired
            
            /*  Persistent/Managed State (object managed by Hibernate session)
                if there is any change happened to the object in its detached 
                state hibernate also make those changes to the database as
                now managedStudent have changes in Persistent state 
            */
            Student managedStudent = session.merge(student); 
            
            //transaction 4
            transaction = session.beginTransaction();
            managedStudent.setCity("Auckland");
            transaction.commit();
            
            // Detached State (object no longer managed by Hibernate session)
            session.close();
            
            
            Session session2 = factory.openSession();
            
            // Persistent/Managed State (object managed by Hibernate session2)
            Student mergeStudent = session2.merge(managedStudent);
            
            //transaction 5
            transaction = session2.beginTransaction();
            mergeStudent.setCity("London");
            transaction.commit(); //An UPDATE query automatically fired
            
            //transaction 6
            transaction = session2.beginTransaction();
            
            // Removed State (object removed from the database)
            session2.remove(mergeStudent);
            transaction.commit(); // A DELETE query will be fired
            
            Student mStudent = session2.merge(mergeStudent);
            
            //transaction 7
            transaction = session2.beginTransaction();
            mStudent.setCity("Berlin");
            transaction.commit(); // An INSERT query will be fired
            
            // Detached State (object no longer managed by Hibernate session2)
            session2.close();
            
        } catch (Exception ex) {
            if (transaction != null) {
                try {
                    transaction.rollback();
                } catch (Exception e) {
                    System.out.println("Not able to rollback: " + e.getMessage());
                }
            }
            System.out.println("Exception: " + ex.getMessage());
        } finally {
            
            factory.close();
        }
    }
}
