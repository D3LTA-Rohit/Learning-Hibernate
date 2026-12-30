package com.learning.hibernate;

import com.learning.hibernate.entities.Student;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.stat.Statistics;
import java.util.List;
import org.hibernate.query.Query;

public class QueryCache {

    private static final SessionFactory factory;

    static {
        factory = new Configuration()
                .configure("hql.cfg.xml")
                .buildSessionFactory();
    }

    public static void main(String[] args) {
        Statistics stats = factory.getStatistics();
        stats.setStatisticsEnabled(true);
        stats.clear();

        // Clear previous query cache entries for a fresh test
        factory.getCache().evictQueryRegions();

        // First Session
        try (Session session1 = factory.openSession()) {

            Query<Student> query = session1.createQuery(
                    "FROM Student s WHERE s.city = :city",
                    Student.class)
                    .setParameter("city", "South Hampton")
                    .setCacheable(true);

            System.out.println("Query cacheable: " + query.isCacheable());

            List<Student> result = query.getResultList();
            System.out.println("First query result: " + result);
        }

        // Second Session
        try (Session session2 = factory.openSession()) {

            Query<Student> query = session2.createQuery(
                    "FROM Student s WHERE s.city = :city",
                    Student.class)
                    .setParameter("city", "South Hampton")
                    .setCacheable(true);

            System.out.println("Query cacheable: " + query.isCacheable());

            List<Student> result = query.getResultList();
            System.out.println("Second query result: " + result);
            
        } finally {
            // Statistics
            System.out.println("\nQuery Cache Hits: "
                    + stats.getQueryCacheHitCount());

            System.out.println("Query Cache Misses: "
                    + stats.getQueryCacheMissCount());

            System.out.println("Query Cache Puts: "
                    + stats.getQueryCachePutCount());

            factory.close();
        }
    }

}
