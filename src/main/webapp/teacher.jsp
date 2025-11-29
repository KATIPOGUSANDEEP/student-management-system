<!DOCTYPE html>
<html>
<head>
    <title>Teacher Section</title>
</head>
<body>

<h1>Teacher Details Form</h1>
<p style="color:green;">
    ${message}
</p>


<form action="teacher" method="post">

    <label>Teacher Name:</label><br>
    <input type="text" name="name"><br><br>

    <label>Teacher ID:</label><br>
    <input type="text" name="id"><br><br>

    <label>Subject:</label><br>
    <input type="text" name="subject"><br><br>

    <button type="submit">Save Teacher</button>

</form>

<br>
<a href="dashboard.jsp">⬅ Back to Dashboard</a>

</body>
</html>
