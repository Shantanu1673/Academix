<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Student List</title>
</head>
<body>
    <h2>Registered Students</h2>

    <c:if test="${empty students}">
        <p>No students registered yet.</p>
    </c:if>

    <c:if test="${not empty students}">
        <table border="1" cellpadding="8" cellspacing="0">
            <tr>
                <th>ID</th>
                <th>Name</th>
                <th>Email</th>
                <th>Contact</th>
                <th>Address</th>
                <th>Resume</th>
                <th>Course</th>
                <th>Actions</th>
            </tr>

            <c:forEach var="student" items="${students}">
                <tr>
                    <td>${student.id}</td>
                    <td>${student.name}</td>
                    <td>${student.email}</td>
                    <td>${student.contactNumber}</td>
                    <td>${student.address}</td>
                    <td>
                        <a href="${pageContext.request.contextPath}/uploads/${student.resumeFileName}" target="_blank">
                            Download
                        </a>
                    </td>
                    <td>${student.course.name}</td>
                    <td>
                        <a href="${pageContext.request.contextPath}/admin/student/edit/${student.id}">Edit</a> |
                        <a href="${pageContext.request.contextPath}/admin/student/delete/${student.id}" onclick="return confirm('Are you sure?')">Delete</a>
                    </td>
                </tr>
            </c:forEach>
        </table>
    </c:if>

</body>
</html>
