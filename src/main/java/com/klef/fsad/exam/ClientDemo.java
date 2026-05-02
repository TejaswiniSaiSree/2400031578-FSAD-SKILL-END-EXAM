package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.Date;

public class ClientDemo {
    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        // Insert
        Restaurant r = new Restaurant(1, "ABC Restaurant", new Date(), "OPEN");
        session.save(r);

        // Update using HQL
        String hql = "update Restaurant set name=:name, status=:status where id=:id";

        Query query = session.createQuery(hql);
        query.setParameter("name", "Updated Restaurant");
        query.setParameter("status", "CLOSED");
        query.setParameter("id", 1);

        int result = query.executeUpdate();

        System.out.println("Rows Updated: " + result);

        tx.commit();
        session.close();
    }
}