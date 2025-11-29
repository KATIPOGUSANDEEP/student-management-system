package com.stp.model;

public class Student {
    private String studentId;
    private String name;
    private String section;
    private String examSection;
    private int prelimMarks;

    public Student(String studentId, String name, String section, String examSection, int prelimMarks) {
        this.studentId = studentId;
        this.name = name;
        this.section = section;
        this.examSection = examSection;
        this.prelimMarks = prelimMarks;
    }

    public String getStudentId() { return studentId; }
    public String getName() { return name; }
    public String getSection() { return section; }
    public String getExamSection() { return examSection; }
    public int getPrelimMarks() { return prelimMarks; }
}

