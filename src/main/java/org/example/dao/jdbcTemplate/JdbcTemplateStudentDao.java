package org.example.dao.jdbcTemplate;

import org.example.dao.StudentDao;
import org.example.model.Student;
import org.springframework.context.annotation.Profile;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@Profile("jdbctemplate")
public class JdbcTemplateStudentDao implements StudentDao {


    private final JdbcTemplate jdbc;

    public JdbcTemplateStudentDao(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @Override
    public void addStudent(Student student) {
        jdbc.update("INSERT INTO students (name, email) VALUES (?, ?)",
                student.getFullName(), student.getEmailAddress());
    }

    @Override
    public List<Student> getAllStudents() {
        return jdbc.query("SELECT * FROM students",
                (rs, rowNum) -> new Student(rs.getLong("id"), rs.getString("name"), rs.getString("email")));
    }

    @Override
    public void modifyStudentEmail(Long studentId, String newEmail) {
        jdbc.update("UPDATE students SET email=? WHERE id=?", newEmail, studentId);
    }

    @Override
    public void removeStudent(Long studentId) {
        jdbc.update("DELETE FROM students WHERE id=?", studentId);
    }
}
