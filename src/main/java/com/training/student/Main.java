package com.training.student;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.training.student.config.AppConfig;
import com.training.student.model.Student;
import com.training.student.service.StudentService;

public class Main {
    public static void main(String[] args) {
        try (AnnotationConfigApplicationContext context =
                     new AnnotationConfigApplicationContext(AppConfig.class)) {

            StudentService service = context.getBean(StudentService.class);
            service.registerStudent(
                    new Student(1, "Rahul Sharma", "rahul@example.com", "Java", 22));
            service.displayStudents();
            System.out.println("--- ADD ---");
            service.registerStudent(new Student(2, "Priya Reddy", "priya@example.com", "Angular", 21));
            service.registerStudent(new Student(3, "Arjun Rao", "arjun@example.com", "Spring", 23));
            service.displayStudents();

            System.out.println("--- SEARCH ---");
            System.out.println(service.findStudent(2));
            try {
                service.findStudent(99);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }

            System.out.println("--- UPDATE ---");
            service.updateStudent(new Student(1, "Rahul Sharma", "rahul@example.com", "Python", 22));
            service.displayStudents();

            System.out.println("--- DELETE ---");
            service.deleteStudent(3);
            service.displayStudents();

            System.out.println("--- INVALID INPUT ---");
            try {
                service.registerStudent(new Student(4, "", "test@example.com", "Java", 20));
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}