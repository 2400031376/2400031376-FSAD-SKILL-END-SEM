package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import java.util.Date;

public class ClientDemo {

    public static void main(String[] args) {

        SessionFactory factory = new Configuration().configure().buildSessionFactory();
        Session session = factory.openSession();

        // ========================
        // I. INSERT OPERATION
        // ========================
        session.beginTransaction();

        CustomerAccount c = new CustomerAccount(
                "Mani Teja",
                "Savings Account",
                new Date(),
                "Active"
        );

        session.save(c);

        session.getTransaction().commit();
        System.out.println("Inserted Successfully");

        // ========================
        // II. UPDATE OPERATION
        // ========================
        session.beginTransaction();

        int updateId = c.getId();  // use inserted ID

        CustomerAccount updateCustomer = session.get(CustomerAccount.class, updateId);

        if (updateCustomer != null) {
            updateCustomer.setName("Updated Name");
            updateCustomer.setStatus("Inactive");

            session.update(updateCustomer);
            System.out.println("Updated Successfully");
        } else {
            System.out.println("Record Not Found");
        }

        session.getTransaction().commit();

        session.close();
        factory.close();
    }
}