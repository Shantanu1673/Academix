<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>All Courses</title>
</head>
<body>
    <h2>Course List</h2>

    <a href="${pageContext.request.contextPath}/admin/course/add">+ Add New Course</a>
    <br><br>

    <c:if test="${empty courses}">
        <p>No courses available.</p>
    </c:if>

    <c:if test="${not empty courses}">
        <table border="1" cellpadding="8" cellspacing="0">
            <tr>
                <th>ID</th>
                <th>Name</th>
                <th>Duration</th>
                <th>Price</th>
                <th>Actions</th>
            </tr>
            <c:forEach var="c" items="${courses}">
                <tr>
                    <td>${c.id}</td>
                    <td>${c.name}</td>
                    <td>${c.duration}</td>
                    <td>${c.price}</td>
                    <td>
                        <a href="${pageContext.request.contextPath}/admin/course/delete/${c.id}" onclick="return confirm('Are you sure?')">Delete</a>
                    </td>
                </tr>
            </c:forEach>
        </table>
    </c:if>

</body>
</html>
