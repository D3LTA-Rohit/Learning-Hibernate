package com.learning.hibernate;

import com.learning.hibernate.entities.Address;
import com.learning.hibernate.entities.mapping.Answer;
import com.learning.hibernate.entities.mapping.Person;
import com.learning.hibernate.entities.mapping.Question;
import com.learning.hibernate.entities.Student;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class Read {
    private static final SessionFactory factory;

    static {
        Configuration configuration = new Configuration()
                .configure("hibernate.cfg.xml");
        factory = configuration.buildSessionFactory();
    }
    public static void main(String[] args) {
        Address address;
        Student student;
        Question question;
        Answer answer;
        Person person;

        //fetching data to database
        try (Session session = factory.openSession()) {

            student = session.find(Student.class, 12);
            System.out.println(student + "\n");

            student = session.find(Student.class, 13);
            System.out.println(student + "\n");

            address = session.getReference(Address.class, 1);
            System.out.println(address + "\n");

            question = session.find(Question.class, 123);
            System.out.println(question + "\n");

            answer = session.find(Answer.class, 450);
            System.out.println(answer + "\n");

            person = session.find(Person.class, 123456789);
            System.out.println(person + "\n");

            person = session.find(Person.class, 987654321);
            System.out.println(person + "\n");

        } catch (Exception ex) {
            System.out.println("Exception: " + ex);
        }finally{
            factory.close();
        }
    }
}
