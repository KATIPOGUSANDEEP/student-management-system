package com.stp.dao;

import com.stp.model.Student;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class StudentDao {

    private static final String INSERT_SQL =
            "INSERT INTO students (student_id, name, section, exam_section, prelim_marks) VALUES (?, ?, ?, ?, ?)";

    public boolean saveStudent(Student student) {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(INSERT_SQL)) {

            ps.setString(1, student.getStudentId());
            ps.setString(2, student.getName());
            ps.setString(3, student.getSection());
            ps.setString(4, student.getExamSection());
            ps.setInt(5, student.getPrelimMarks());

            int rows = ps.executeUpdate();
            return rows > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}
