package com.klef.fsad.exam;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import java.util.Date;
public class ClientDemo
{
    @SuppressWarnings("rawtypes")
	public static void main(String[] args)
    {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        Restaurant r = new Restaurant();
        r.setName("Spicy Hub12233");
        r.setDate(new Date());
        r.setStatus("OPEN");
        r.setLocation("Hyderabad");
        r.setRating(4.5);
        session.save(r);
        System.out.println("Record Inserted Successfully");
        tx.commit();
        session.beginTransaction();
        String hql = "UPDATE Restaurant SET name = :name, status = :status WHERE id = :id";
        Query query = session.createQuery(hql);
        query.setParameter("name", "Food Paradise");
        query.setParameter("status", "CLOSED");
        query.setParameter("id", 1);
        int rows = query.executeUpdate();
        System.out.println(rows + " record(s) updated using HQL");
        session.getTransaction().commit();
        session.close();
    }
}