package org.example.runner;

import org.example.dao.StudentDao;
import org.example.model.Student;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataTestRunner implements CommandLineRunner {

    private final StudentDao studentDao;

    public DataTestRunner(StudentDao studentDao) {
        this.studentDao = studentDao;
    }

    @Override
    public void run(String... args) {
        System.out.println("=== INSERT ===");
        studentDao.addStudent(new Student(null, "Alex", "alex@test.com"));
        studentDao.addStudent(new Student(null, "Maria", "maria@test.com"));

        System.out.println("=== FIND ALL ===");
        studentDao.getAllStudents().forEach(System.out::println);

        System.out.println("=== UPDATE ===");
        studentDao.modifyStudentEmail(1L, "alex_updated@test.com");
        System.out.println("=== AFTER UPDATE ===");
        studentDao.getAllStudents().forEach(System.out::println);

        System.out.println("=== DELETE ===");
        studentDao.removeStudent(2L);
        System.out.println("=== FINAL LIST ===");
        studentDao.getAllStudents().forEach(System.out::println);
    }
}
