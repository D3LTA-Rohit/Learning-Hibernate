package com.learning.hibernate;

import com.learning.hibernate.entities.mapping.BankAccount;
import java.util.List;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class Pagination {

    private static final SessionFactory factory;

    static {
        factory = new Configuration()
                .configure("hql.cfg.xml")
                .buildSessionFactory();
    }

    public static void main(String[] args) {
        try (Session session = factory.openSession()) {
            Query<BankAccount> query = session.createQuery("FROM BankAccount",
                    BankAccount.class);
            
            query.setFirstResult(1); // starting record index
            query.setMaxResults(4); // total no. of records to be fetched
            
            List<BankAccount> resultList = query.getResultList();
            
            resultList.stream().forEach(System.out::println);
            
        } catch (Exception ex) {
            System.out.println("Exception: " + ex.getMessage());

        } finally {
            factory.close();
        }
    }
}
