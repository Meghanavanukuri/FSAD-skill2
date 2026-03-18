package com.Skill2;

import org.hibernate.Session;
import org.hibernate.Transaction;

public class App {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        // 🔹 1. INSERT
        Product p1 = new Product("Laptop", "Dell i5", 75000, 10);
        Product p2 = new Product("Mobile", "Samsung Galaxy", 30000, 20);

        session.save(p1);
        session.save(p2);

        System.out.println("Products inserted successfully");

        tx.commit();

        // 🔹 2. RETRIEVE
        session = HibernateUtil.getSessionFactory().openSession();
        Product product = session.get(Product.class, 1);

        System.out.println("\nRetrieved Product:");
        System.out.println("ID: " + product.getId());
        System.out.println("Name: " + product.getName());
        System.out.println("Price: " + product.getPrice());
        System.out.println("Quantity: " + product.getQuantity());

        // 🔹 3. UPDATE
        tx = session.beginTransaction();
        product.setPrice(70000);
        product.setQuantity(15);
        session.update(product);
        tx.commit();
        System.out.println("\nProduct updated successfully");

        // 🔹 4. DELETE
        tx = session.beginTransaction();
        session.delete(product);
        tx.commit();
        System.out.println("Product deleted successfully");

        session.close();
    }
}
