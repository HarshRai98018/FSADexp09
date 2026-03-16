package com.klu.studentapi.service.impl;

import com.klu.studentapi.entity.Student;
import com.klu.studentapi.exception.InvalidInputException;
import com.klu.studentapi.exception.StudentNotFoundException;
import com.klu.studentapi.repository.StudentRepository;
import com.klu.studentapi.service.StudentService;
import org.springframework.stereotype.Service;

@Service
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;

    public StudentServiceImpl(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Override
    public Student getStudentById(String id) {
        Long studentId;
        try {
            studentId = Long.parseLong(id);
        } catch (NumberFormatException ex) {
            throw new InvalidInputException("Invalid student id format. Please provide a numeric id.");
        }

        return studentRepository.findById(studentId)
                .orElseThrow(() -> new StudentNotFoundException("Student not found with id: " + studentId));
    }
}
