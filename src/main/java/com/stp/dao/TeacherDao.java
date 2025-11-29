package com.stp.dao;

import com.stp.model.Teacher;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class TeacherDao {

    private static final String INSERT_SQL =
            "INSERT INTO teachers (teacher_id, name, subject) VALUES (?, ?, ?)";

    public boolean saveTeacher(Teacher teacher) {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(INSERT_SQL)) {

            ps.setString(1, teacher.getTeacherId());
            ps.setString(2, teacher.getName());
            ps.setString(3, teacher.getSubject());

            int rows = ps.executeUpdate();
            return rows > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}

