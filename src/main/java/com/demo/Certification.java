package com.demo;

import org.springframework.stereotype.Component;

@Component
public class Certification {

    private int id;
    private String name;
    private String dateOfCompletion;

    public Certification() {
        // Default values (Spring uses no-arg constructor)
        this.id = 101;
        this.name = "AWS Certified Developer";
        this.dateOfCompletion = "2024-03-15";
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDateOfCompletion() { return dateOfCompletion; }
    public void setDateOfCompletion(String dateOfCompletion) {
        this.dateOfCompletion = dateOfCompletion;
    }

    @Override
    public String toString() {
        return "\n   Certification {" +
               "\n      id             = " + id +
               "\n      name           = " + name +
               "\n      dateOfCompletion = " + dateOfCompletion +
               "\n   }";
    }
}
