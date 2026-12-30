package com.learning.hibernate;

import com.learning.hibernate.entities.Student;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class FirstLevelCache {
    private static final SessionFactory factory;
    
    static{
        factory = new Configuration()
                .configure("hql.cfg.xml")
                .buildSessionFactory();
    }
    
    public static void main(String[] args) {
        try(Session session1 = factory.openSession();
                Session session2 = factory.openSession();){
            
            //record fetched and object stored in session1 cache
            Student student1 = session1.find(Student.class, 12);
            Student student2 = session1.find(Student.class, 12);
            
            //record fetched and object stored in session2 cache
            Student student3 = session2.find(Student.class, 12);
            Student student4 = session2.find(Student.class, 12);
            
            //result true shows the student1 and student2 refernce to same object
            System.out.println("student1 == student2: " + (student1 == student2));
            
            //result true shows the student3 and student4 refernce to same object
            System.out.println("student3 == student4: " + (student3 == student4));
            
            /*  result false shows the student1 and student2 refernce to 
                different object and hibernate fires a query to fetch data 
                from database
            */
            System.out.println("student1 == student3: " + (student1 == student3));
        }catch(Exception ex){
            System.out.println("Exception: " + ex.getMessage());
        }finally{
            factory.close();
        }
    }
}
