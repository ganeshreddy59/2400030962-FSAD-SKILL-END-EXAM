package com.klef.fsad.exam;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import java.util.Date;

public class ClientDemo {
    public static void main(String[] args) {

        SessionFactory sf = new Configuration()
                .configure()
                .addAnnotatedClass(Supplier.class)
                .buildSessionFactory();

        Session session = sf.openSession();
        Transaction tx = session.beginTransaction();

        Supplier s = new Supplier();
        s.name = "ABC Supplier";
        s.description = "Fertilizer Supplier";
        s.date = new Date();
        s.status = "Active";

        session.persist(s);

        tx.commit();
        session.close();
        sf.close();

        System.out.println("Record Inserted Successfully");
    }
}
