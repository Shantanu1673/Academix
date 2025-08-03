<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Available Courses</title>
</head>
<body>
    <h2>Available Courses</h2>

    <c:if test="${empty courses}">
        <p>No courses available at the moment.</p>
    </c:if>

    <c:if test="${not empty courses}">
        <table border="1" cellpadding="8" cellspacing="0">
            <tr>
                <th>Course Name</th>
                <th>Duration</th>
                <th>Price</th>
            </tr>
            <c:forEach var="course" items="${courses}">
                <tr>
                    <td>${course.name}</td>
                    <td>${course.duration}</td>
                    <td>${course.price}</td>
                </tr>
            </c:forEach>
        </table>
    </c:if>

</body>
</html>
