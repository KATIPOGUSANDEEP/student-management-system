package com.stp.controller;

import com.stp.dao.StudentDao;
import com.stp.model.Student;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import java.io.IOException;

public class StudentServlet extends HttpServlet {

    private StudentDao studentDao = new StudentDao();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String studentId = request.getParameter("student_id");
        String name = request.getParameter("name");
        String section = request.getParameter("section");
        String examSection = request.getParameter("exam_section");
        int prelimMarks = Integer.parseInt(request.getParameter("prelim_marks"));

        // Create Student object
        Student student = new Student(studentId, name, section, examSection, prelimMarks);

        // Save student
        boolean success = studentDao.saveStudent(student);

        if (success) {
            request.setAttribute("message", "Student saved successfully!");
        } else {
            request.setAttribute("message", "Failed to save student!");
        }

        // Return back to the same page
        request.getRequestDispatcher("student.jsp").forward(request, response);
    }
}

