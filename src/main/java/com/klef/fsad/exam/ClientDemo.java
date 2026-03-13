package com.klef.fsad.exam;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import java.util.List;

public class ClientDemo {

    public static void main(String[] args) {

        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
        cfg.addAnnotatedClass(Invoice.class);

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

        Invoice i1 = new Invoice("Laptop","12-03-2026","Paid");
        Invoice i2 = new Invoice("Mobile","11-03-2026","Pending");
        
        
        session.save(i1);
        session.save(i2);

        tx.commit();

        List<Invoice> list=session.createQuery("from Invoice",Invoice.class).list();

        for(Invoice i:list)
        {
            System.out.println(i.getId()+" "+i.getName()+" "+i.getDate()+" "+i.getStatus());
        }

        session.close();
        sf.close();
    }
}