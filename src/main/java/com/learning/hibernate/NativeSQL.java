package com.learning.hibernate;

import com.learning.hibernate.entities.Student;
import java.util.List;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.NativeQuery;

public class NativeSQL {

    private static final SessionFactory factory;

    static {
        factory = new Configuration()
                .configure("hql.cfg.xml")
                .buildSessionFactory();
    }

    public static void main(String[] args) {
        try (Session session = factory.openSession()) {
            String nativeQuery = "SELECT * FROM students";
            NativeQuery<Student> query = session.createNativeQuery(nativeQuery,
                    Student.class);
            
            List<Student> resultList = query.getResultList();

            resultList.stream().forEach(System.out::println);

        } catch (Exception ex) {
            System.out.println("Exception: " + ex.getMessage());
        } finally {
            factory.close();
        }
    }
}
