package org.example;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Hibernate and JPA Demo ===");
        System.out.println("Starting the application...");

        // Create EntityManagerFactory using the persistence unit
        System.out.println("1. Creating EntityManagerFactory...");
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("simplePU");
        EntityManager em = emf.createEntityManager();
        System.out.println("   Connected to H2 in-memory database.");

        // Begin transaction to save a new message
        System.out.println("2. Creating and saving a new Message entity...");
        em.getTransaction().begin();
        Message msg = new Message("Hello, Hibernate!");

        em.persist(msg); //  //  This is the actual command that tells Hibernate, "Take this Message object and save it to the database."
        em.getTransaction().commit();
        System.out.println("   Saved: " + msg);

        // Retrieve the message by ID
        System.out.println("3. Retrieving the Message by ID...");
        Message retrieved = em.find(Message.class, msg.getId());
        // em.find(Message.class, msg.getId()): This command tells Hibernate, "Go find me the Message object that has the ID I just saved."
        // Hibernate does the heavy lifting of converting the database record back into a Java object.
        System.out.println("   Retrieved: " + retrieved);
//
        // Delete the message
        System.out.println("4. Deleting the Message...");
        em.getTransaction().begin();
        em.remove(retrieved);
        em.getTransaction().commit();
        System.out.println("   Deleted: " + retrieved);

        // Close resources
        System.out.println("5. Closing resources...");
        em.close();
        emf.close();
        System.out.println("Demo completed!");
    }
}
