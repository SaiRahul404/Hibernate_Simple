package org.example;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Message {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String message;

    // Constructors
    public Message() {}

    public Message(String message) {
        this.message = message;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    @Override
    public String toString() {
        return "Message{id=" + id + ", message='" + message + "'}";
    }


    // EntityManagerFactory
    // EntityManager

    // These are the main tools you need to work with the database. The EntityManagerFactory is like the factory that produces EntityManager tools,
    // and the EntityManager is the actual tool you use to perform the work. You typically only need one factory for your entire application.
}
