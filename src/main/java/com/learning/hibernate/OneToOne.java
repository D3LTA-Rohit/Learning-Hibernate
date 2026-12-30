package com.learning.hibernate;

import com.learning.hibernate.entities.mapping.Answer;
import com.learning.hibernate.entities.mapping.Question;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class OneToOne {
    private static final SessionFactory factory = new Configuration().
            configure("oneToOne.cfg.xml").
            buildSessionFactory();

    public static void insert() {
        //To understand @OneToOne Mapping

        //creating answers
        Answer[] answers = {new Answer(256, "Java is a Programming Language"),
            new Answer(450, "six")};

        //creating questions and setting answers
        Question[] questions = {new Question(123, "What is Java?", answers[0]),
            new Question(456, "How many Infinity stones are in MCU?", answers[1])};

        //setting question for answer
        answers[0].setQuestion(questions[0]);
        answers[1].setQuestion(questions[1]);

        Transaction transaction = null;
        try (Session session = factory.openSession()) {

            transaction = session.beginTransaction();

            //session.persist(answers[0]);
            //session.persist(answers[1]);

            //answer persist automatically with question by using cascade
            session.persist(questions[0]);
            session.persist(questions[1]);

            transaction.commit();
        } catch (Exception ex) {
            if (transaction != null) {
                try {
                    transaction.rollback();
                } catch (Exception e) {
                    System.out.println("Not able to rollback: " + e.getMessage());
                }
            }
            System.out.println("Exception: " + ex.getMessage());
        }
    }

    public static void read() {
        try (Session session = factory.openSession()) {

            Question question = session.find(Question.class, 123);
            System.out.println(question.getQuestion() + " : " + question.getAnswer().getAnswer());

            Answer answer = session.find(Answer.class, 450);
            System.out.println(answer.getQuestion().getQuestion() + " : " + answer.getAnswer());

        } catch (Exception ex) {
            System.out.println("Exception: " + ex.getMessage());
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
