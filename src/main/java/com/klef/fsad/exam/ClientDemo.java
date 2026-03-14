
package com.klef.fsad.exam;

import java.util.List;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ClientDemo {

    public static void main(String[] args) {

        Configuration cfg=new Configuration();
        cfg.configure();
        cfg.addAnnotatedClass(Invoice.class);

        SessionFactory factory=cfg.buildSessionFactory();
        Session session=factory.openSession();

        // Insert Record
        Transaction tx=session.beginTransaction();
        Invoice i=new Invoice(1,"Laptop Purchase","2024-05-10","Paid",75000);
        session.save(i);
        tx.commit();
        System.out.println("Invoice Inserted Successfully");

        // View all records using HQL
        session.beginTransaction();

        String hql="from Invoice";
        Query<Invoice> q=session.createQuery(hql,Invoice.class);
        List<Invoice> list=q.getResultList();

        for(Invoice inv:list)
        {
            System.out.println(inv.getId()+" "+inv.getName()+" "+inv.getDate()+" "+inv.getStatus()+" "+inv.getAmount());
        }

        session.getTransaction().commit();

        session.close();
        factory.close();
    }
}
