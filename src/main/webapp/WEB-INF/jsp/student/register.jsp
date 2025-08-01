<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Student Registration</title>
</head>
<body>
    <h2>Student Registration</h2>

    <form action="${pageContext.request.contextPath}/student/save" method="post" enctype="multipart/form-data">
        <label>Name:</label><br>
        <input type="text" name="name" required><br><br>

        <label>Email:</label><br>
        <input type="email" name="email" required><br><br>

        <label>Contact Number:</label><br>
        <input type="text" name="contactNumber" required><br><br>

        <label>Address:</label><br>
        <textarea name="address" rows="3" cols="30" required></textarea><br><br>

        <label>Resume (PDF/Doc):</label><br>
        <input type="file" name="resume" accept=".pdf,.doc,.docx" required><br><br>

        <label>Select Course:</label><br>
        <select name="course.id" required>
            <option value="" disabled selected>-- Select Course --</option>
            <c:forEach var="course" items="${courses}">
                <option value="${course.id}">${course.name} - ${course.duration} - ₹${course.price}</option>
            </c:forEach>
        </select><br><br>

        <input type="submit" value="Register">
    </form>

    <br/>
    <c:if test="${not empty message}">
        <p style="color: green">${message}</p>
    </c:if>

</body>
</html>
