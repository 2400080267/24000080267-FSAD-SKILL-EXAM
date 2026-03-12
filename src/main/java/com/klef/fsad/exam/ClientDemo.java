package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ClientDemo 
{
    public static void main(String[] args) 
    {

        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

        // Insert record
        Ticket t = new Ticket();
        t.setId(1);
        t.setName("Movie Ticket");
        t.setDate("12-03-2026");
        t.setStatus("Booked");
        t.setPrice(250);

        session.save(t);

        // HQL Update using positional parameters
        Query q = session.createQuery(
        "update Ticket set name=?1, status=?2 where id=?3");

        q.setParameter(1, "Concert Ticket");
        q.setParameter(2, "Confirmed");
        q.setParameter(3, 1);

        int rows = q.executeUpdate();

        System.out.println("Rows Updated = " + rows);

        tx.commit();

        session.close();
        sf.close();
    }
}