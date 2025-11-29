package com.stp.controller;

import com.stp.dao.TeacherDao;
import com.stp.model.Teacher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;

import java.io.IOException;

public class TeacherServlet extends HttpServlet {

    private TeacherDao teacherDao = new TeacherDao();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");
        String id = request.getParameter("id");
        String subject = request.getParameter("subject");

        Teacher teacher = new Teacher(id, name, subject);

        boolean success = teacherDao.saveTeacher(teacher);

        if (success) {
            request.setAttribute("message", "Teacher saved successfully in database!");
        } else {
            request.setAttribute("message", "Failed to save teacher in database.");
        }

        request.getRequestDispatcher("teacher.jsp").forward(request, response);
    }
}
