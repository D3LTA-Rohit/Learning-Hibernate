package com.learning.hibernate;

import com.learning.hibernate.entities.Student;
import org.hibernate.stat.Statistics;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class SecondLevelCache {

    private static final SessionFactory factory;

    static {
        
        factory = new Configuration()
                .configure("hql.cfg.xml")
                .buildSessionFactory();
    }

    public static void main(String[] args) {
        /*  To see if caching works
         */
        Statistics stats = factory.getStatistics();
        stats.setStatisticsEnabled(true);
        stats.clear();
        System.out.println("Statistics enabled: " + stats.isStatisticsEnabled());

        try (Session session1 = factory.openSession(); Session session2 = factory.openSession()) {

            /*  record fetched and object stored in session1 cache
                as well as in SessionFactory cache
             */
            Student student1 = session1.find(Student.class, 12);
            System.out.println("\nstudent1:" + student1);

            /*  record fetched from SessionFactory cache 
                and object stored in session2 cache
             */
            Student student2 = session2.find(Student.class, 12);
            System.out.println("student2:" + student2);

            /*  Both sessions retrieve the same entity data,
                but maintain separate Java object instances.
             */
            System.out.println("\nstudent1 == student2: " + (student1 == student2));

            System.out.println("\nL2 Cache Misses: "
                    + stats.getSecondLevelCacheMissCount());

            System.out.println("L2 Cache Puts: "
                    + stats.getSecondLevelCachePutCount());

            System.out.println("L2 Cache Hits: "
                    + stats.getSecondLevelCacheHitCount());

            System.out.println("\nCache Regions:");

            for (String region : stats.getSecondLevelCacheRegionNames()) {
                System.out.println("Region: " + region);

                var regionStats = stats.getDomainDataRegionStatistics(region);

                System.out.println("Misses: " + regionStats.getMissCount());
                System.out.println("Puts: " + regionStats.getPutCount());
                System.out.println("Hits: " + regionStats.getHitCount());
            }

        } catch (Exception ex) {
            System.out.println("Exception: " + ex.getMessage());
        } finally {
            factory.close();
        }
    }
}
