package com.klef.fsad.exam;

import java.util.Date;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class ClientDemo {

 public static void main(String[] args) {

     Configuration cfg = new Configuration();
     cfg.configure("hibernate.cfg.xml");

     SessionFactory sf = cfg.buildSessionFactory();

     insertSupplier(sf);
     updateSupplier(sf, 1);

     sf.close();
 }

 public static void insertSupplier(SessionFactory sf) {

     Session session = sf.openSession();
     Transaction tx = session.beginTransaction();

     Supplier s = new Supplier(
         "ABC Suppliers",
         "Stationery Supplier",
         new Date(),
         "Active",
         "abc@gmail.com",
         "9876543210"
     );

     session.save(s);

     tx.commit();
     session.close();

     System.out.println("Inserted Successfully");
 }

 public static void updateSupplier(SessionFactory sf, int id) {

     Session session = sf.openSession();
     Transaction tx = session.beginTransaction();

     Supplier s = session.get(Supplier.class, id);

     if (s != null) {
         s.setName("Updated Name");
         s.setStatus("Inactive");
         session.update(s);
         System.out.println("Updated Successfully");
     } else {
         System.out.println("Record Not Found");
     }

     tx.commit();
     session.close();
 }
}
