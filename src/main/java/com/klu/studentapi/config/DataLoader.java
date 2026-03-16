package com.klu.studentapi.config;

import com.klu.studentapi.entity.Student;
import com.klu.studentapi.repository.StudentRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner loadStudents(StudentRepository studentRepository) {
        return args -> {
            if (studentRepository.count() == 0) {
                studentRepository.save(new Student(1L, "Aarav", "CSE"));
                studentRepository.save(new Student(2L, "Diya", "ECE"));
                studentRepository.save(new Student(3L, "Rahul", "Mechanical"));
            }
        };
    }
}
