package com.skill16.config;

import com.skill16.entity.Student;
import com.skill16.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private StudentRepository studentRepository;

    @Override
    public void run(String... args) {

        if (studentRepository.count() == 0) {

            studentRepository.save(new Student(
                    "Alice Johnson",
                    "alice@college.edu",
                    "Computer Science"
            ));

            studentRepository.save(new Student(
                    "Bob Smith",
                    "bob@college.edu",
                    "Information Technology"
            ));

            studentRepository.save(new Student(
                    "Carol White",
                    "carol@college.edu",
                    "Data Science"
            ));

            System.out.println("✅ Sample students seeded successfully.");
            System.out.println("📄 Swagger UI → http://localhost:8080/swagger-ui/index.html");
            System.out.println("🗄 H2 Console → http://localhost:8080/h2-console");
        }
    }
}