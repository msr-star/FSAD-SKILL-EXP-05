package com.demo;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MainApp {

    public static void main(String[] args) {

        // Load the Spring IoC container using Java-based configuration
        ApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);

        // Retrieve the Student bean from the container
        Student student = context.getBean(Student.class);

        // Print all student details (includes injected Certification object)
        System.out.println("========================================");
        System.out.println("   Spring @Autowired Demo - Output");
        System.out.println("========================================");
        System.out.println(student);
        System.out.println("========================================");

        // Close the context
        ((AnnotationConfigApplicationContext) context).close();
    }
}
