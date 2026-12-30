package com.learning.hibernate;

import com.learning.hibernate.entities.mapping.BankAccount;
import com.learning.hibernate.entities.mapping.Person;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.ArrayList;
import java.util.List;

public class OneToMany {
    private static final SessionFactory factory;

    static {
        factory = new Configuration()
                .configure("oneToMany.cfg.xml")
                .buildSessionFactory();
    }

    private static void insert(){
        //TO understand @OneToMany Mapping
        BankAccount account1=new BankAccount(12345,"UBOI007","KM Public School, Bhiwani");
        BankAccount account2=new BankAccount(67890,"SBI4400","Vikas Nagar, Bhiwani");
        BankAccount account3=new BankAccount(54321,"UBOI007","Rohtak Gate, Bhiwani");
        BankAccount account4=new BankAccount(98765,"SBI4400","Dinod Gate, Bhiwani");

        List<BankAccount> person1Accounts = new ArrayList<>();
        List<BankAccount> person2Accounts = new ArrayList<>();

        person1Accounts.add(account1);
        person1Accounts.add(account2);

        person2Accounts.add(account3);
        person2Accounts.add(account4);

        Person person1 = new Person(123456789,"ABC",23,person1Accounts);
        Person person2 = new Person(987654321,"XYZ",25,person2Accounts);

        for (BankAccount account:person1Accounts) {
            account.setPerson(person1);
        }

        for (BankAccount account:person2Accounts) {
            account.setPerson(person2);
        }

        Transaction transaction = null;
        try (Session session = factory.openSession()) {

            transaction = session.beginTransaction();

            session.persist(person1);
            session.persist(person2);

/*          account persist automatically when person persist, using cascading
            session.persist(account1);
            session.persist(account2);
            session.persist(account3);
            session.persist(account4);
*/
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

            Person person1 = session.find(Person.class,123456789);
            Person person2 = session.find(Person.class, 987654321);

            System.out.println(person1);
            System.out.println(person2);

        } catch (Exception e) {
            System.out.println("Exception: " + e.getMessage());
        }
    }
    public static void main(String[] args) {
        try{
            insert();
            read();
        }finally {
           factory.close();
        }
    }
}
