<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Edit Student</title>
</head>
<body>
    <h2>Edit Student Information</h2>

    <form action="${pageContext.request.contextPath}/admin/student/update" method="post">
        <input type="hidden" name="id" value="${student.id}" />

        <label>Name:</label><br>
        <input type="text" name="name" value="${student.name}" required><br><br>

        <label>Email:</label><br>
        <input type="email" name="email" value="${student.email}" required><br><br>

        <label>Contact Number:</label><br>
        <input type="text" name="contactNumber" value="${student.contactNumber}" required><br><br>

        <label>Address:</label><br>
        <textarea name="address" rows="3" cols="30" required>${student.address}</textarea><br><br>

        <label>Course:</label><br>
        <select name="course.id" required>
            <c:forEach var="course" items="${courses}">
                <option value="${course.id}" 
                    <c:if test="${course.id == student.course.id}">selected</c:if>>
                    ${course.name} - ${course.duration} - ₹${course.price}
                </option>
            </c:forEach>
        </select><br><br>

        <input type="submit" value="Update Student">
    </form>

</body>
</html>
