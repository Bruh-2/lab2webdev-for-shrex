package org.example.dao;

import org.example.model.Student;
import java.util.List;

public interface StudentDao {
    void addStudent(Student student);
    List<Student> getAllStudents();
    void modifyStudentEmail(Long studentId, String newEmail);
    void removeStudent(Long studentId);
}
