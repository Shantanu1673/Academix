<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Add New Course</title>
</head>
<body>
    <h2>Add New Course</h2>

    <form action="${pageContext.request.contextPath}/admin/course/save" method="post">
        <label>Course Name:</label><br>
        <input type="text" name="name" required><br><br>

        <label>Duration:</label><br>
        <input type="text" name="duration" required><br><br>

        <label>Price (₹):</label><br>
        <input type="number" name="price" required><br><br>

        <input type="submit" value="Add Course">
    </form>
</body>
</html>
