package com.klef.fsad.exam;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ClientDemo {

    public static void main(String[] args) {

        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

        // Delete old records first to avoid duplicate primary key error
        session.createMutationQuery("delete from Invoice").executeUpdate();

        // Insert records
        Invoice i1 = new Invoice(101, "Dharani", "2026-05-02", "Paid", 5000);
        Invoice i2 = new Invoice(102, "Ravi", "2026-05-03", "Pending", 3000);
        Invoice i3 = new Invoice(103, "Anu", "2026-05-04", "Paid", 7000);

        session.persist(i1);
        session.persist(i2);
        session.persist(i3);

        tx.commit();

        System.out.println("Records inserted successfully");

        // HQL using positional parameter
        Query<Invoice> query = session.createQuery(
                "from Invoice where status = ?1", Invoice.class);

        query.setParameter(1, "Paid");

        List<Invoice> list = query.list();

        System.out.println("Paid Invoices:");

        for (Invoice inv : list) {
            System.out.println(inv.getId() + " " +
                    inv.getName() + " " +
                    inv.getDate() + " " +
                    inv.getStatus() + " " +
                    inv.getAmount());
        }

        session.close();
        sf.close();
    }
}