package org.example.dao.jdbcclient;

import jakarta.annotation.PostConstruct;
import org.example.dao.StudentDao;
import org.example.model.Student;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@Repository
@Profile("jdbcclient")
public class JdbcClientStudentDao implements StudentDao {


    private final DataSource ds;

    public JdbcClientStudentDao(DataSource ds) {
        this.ds = ds;
    }

    @PostConstruct
    public void init() {
        System.out.println(">>> JdbcClientStudentDao CREATED <<<");
    }


    @Override
    public void addStudent(Student student) {
        try (Connection conn = ds.getConnection();
             PreparedStatement st = conn.prepareStatement("INSERT INTO students (name, email) VALUES (?, ?)")) {
            st.setString(1, student.getFullName());
            st.setString(2, student.getEmailAddress());
            st.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error inserting student", e);
        }
    }

    @Override
    public List<Student> getAllStudents() {
        List<Student> list = new ArrayList<>();
        try (Connection conn = ds.getConnection();
             PreparedStatement st = conn.prepareStatement("SELECT * FROM students");
             ResultSet rs = st.executeQuery()) {

            while (rs.next()) {
                list.add(new Student(rs.getLong("id"), rs.getString("name"), rs.getString("email")));
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error fetching students", e);
        }
        return list;
    }

    @Override
    public void modifyStudentEmail(Long studentId, String newEmail) {
        try (Connection conn = ds.getConnection();
             PreparedStatement st = conn.prepareStatement("UPDATE students SET email=? WHERE id=?")) {
            st.setString(1, newEmail);
            st.setLong(2, studentId);
            st.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error updating student", e);
        }
    }

    @Override
    public void removeStudent(Long studentId) {
        try (Connection conn = ds.getConnection();
             PreparedStatement st = conn.prepareStatement("DELETE FROM students WHERE id=?")) {
            st.setLong(1, studentId);
            st.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error deleting student", e);
        }
    }
}
