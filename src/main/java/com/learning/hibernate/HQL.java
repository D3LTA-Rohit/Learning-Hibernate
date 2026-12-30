package com.learning.hibernate;

import com.learning.hibernate.entities.Student;

import java.util.List;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.MutationQuery;
import org.hibernate.query.Query;

public class HQL {

    private static final SessionFactory factory;

    static {
        factory = new Configuration()
                .configure("hql.cfg.xml")
                .buildSessionFactory();
    }

    public static void main(String[] args) {
        Transaction transaction = null;
        try (Session session = factory.openSession()) {

            /*  SELECT multiple records 
                Student is name of the entity not the table name
             */
            String selectQuery = "SELECT s FROM Student s";
            Query<Student> query1 = session.createQuery(selectQuery, Student.class);
            
            List<Student> resultList = query1.getResultList();
            System.out.println("\nSELECT multiple records:\n");
            for (var student : resultList) {
                System.out.println(student);
            }

            /*  SELECT single record with parameterized query
                course is attribute in entity, it is possible that there 
                is a different name for the column in actual table
             */
            selectQuery = "FROM Student WHERE certificate.course = :course";
            Query<Student> query2 = session.createQuery(selectQuery, Student.class);

            query2.setParameter("course", "Hibernate"); // setting parameter

            Student resultStudent = query2.getSingleResult();
            System.out.println("\nSELECT single record:\n");
            System.out.println(resultStudent);

            /*  SELECT prarticular columns from table 
             */
            selectQuery = "SELECT id, name FROM Student";
            Query<Object[]> query3 = session.createQuery(selectQuery, Object[].class);

            List<Object[]> resultSet = query3.getResultList();
            System.out.println("\nSELECT particular columns:\n");
            for (Object[] row : resultSet) {
                System.out.println(row[0] + " - " + row[1]);
            }

            /*  UPDATE record(s) in table 
             */
            transaction = session.beginTransaction();
            String updateQuery = "UPDATE Student SET city = :city "
                    + "WHERE id IN (:ids)";
            MutationQuery query4 = session.createMutationQuery(updateQuery);
            query4.setParameter("city", "South Hampton");
            query4.setParameterList("ids", List.of(12, 13));

            int updatedRows = query4.executeUpdate();
            System.out.println("\nUpdated Row(s): " + updatedRows);
            transaction.commit();

            /*  DELETE record(s) in table 
            
            transaction = session.beginTransaction();
            String deleteQuery = "DELETE FROM Student WHERE id IN (:ids)";
            MutationQuery query5 = session.createMutationQuery(deleteQuery);
            query5.setParameterList("ids",List.of(13,15));
            
            int deletedRows = query5.executeUpdate();
            System.out.println("\nDeleted Row(s): " + affectedRows);
            transaction.commit();
             */
            
            /*  AGGREGATE FUNCTIONS, GROUP BY AND ORDER BY 
             */
            String aggregateQuery = "SELECT city, COUNT(id) FROM Student "
                    + "GROUP BY city ORDER BY city";
            Query<Object[]> query6 = session.createQuery(aggregateQuery, Object[].class);

            resultSet = query6.getResultList();
            System.out.println("\nAGGREGATE FUNCTION: \n");
            for (var row : resultSet) {
                System.out.println(row[0] + " - " + row[1]);
            }

            /*  JOIN 
             */
            String joinQuery = "SELECT p.aadhaarNo, p.name, p.age, "
                    + "a.accountNo, a.ifscCode, a.branchName "
                    + "FROM Person p INNER JOIN p.account a";
            Query<Object[]> query7 = session.createQuery(joinQuery, Object[].class);

            resultSet = query7.getResultList();
            System.out.println("\nJOIN:\n");
            for (var row : resultSet) {
                for(Object element: row){
                    System.out.print(element + " - ");
                }
                System.out.println();
            }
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
