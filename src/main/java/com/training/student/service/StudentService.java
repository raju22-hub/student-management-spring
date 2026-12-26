package com.training.student.service;

import com.training.student.model.Student;
import com.training.student.repository.StudentRepository;

public class StudentService {
    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }
    public void registerStudent(Student student) {
        validate(student);
        if (repository.findById(student.getId()).isPresent()) {
            throw new IllegalArgumentException("ID already exists: " + student.getId());
        }
        repository.save(student);
    }

    private void validate(Student s) {
        if (s.getFullName() == null || s.getFullName().trim().isEmpty()) {
            throw new IllegalArgumentException("Name is required.");
        }
        if (s.getEmail() == null || !s.getEmail().contains("@")) {
            throw new IllegalArgumentException("Enter a valid email.");
        }
        if (s.getCourse() == null || s.getCourse().trim().isEmpty()) {
            throw new IllegalArgumentException("Course is required.");
        }
        if (s.getAge() < 16 || s.getAge() > 100) {
            throw new IllegalArgumentException("Age must be from 16 to 100.");
        }
    }
    public void displayStudents() {
        for (Student s : repository.findAll()) {
        	System.out.println(s);
            
        }
    }

    public void deleteStudent(int id) {
        if (!repository.deleteById(id) ) {
            throw new IllegalArgumentException("Student not found: " + id);
        }
    }
    public Student findStudent(int id) {
        return repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Student not found: " + id));
    }

    public void updateStudent(Student student) {
        validate(student);
        if (!repository.update(student)) {
            throw new IllegalArgumentException("Student not found: " + student.getId());
        }
    }
}