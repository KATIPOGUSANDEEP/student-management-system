<!DOCTYPE html>
<html>
<head>
    <title>Student Section</title>
</head>
<body>

<h1>Student Details Form</h1>
<p style="color:green;">
    ${message}
</p>

<form action="student" method="post">

    <label>Student ID:</label><br>
    <input type="text" name="student_id" required><br><br>

    <label>Student Name:</label><br>
    <input type="text" name="name" required><br><br>

    <label>Section:</label><br>
    <input type="text" name="section" required><br><br>

    <label>Exam Section:</label><br>
    <input type="text" name="exam_section" required><br><br>

    <label>Preliminary Test Marks:</label><br>
    <input type="number" name="prelim_marks" required><br><br>

    <button type="submit">Save Student</button>

</form>

<br>
<a href="dashboard.jsp">⬅ Back to Dashboard</a>

</body>
</html>
