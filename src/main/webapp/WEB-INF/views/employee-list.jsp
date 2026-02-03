<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<body>
    <h2>Employee List</h2>
    <a href="${pageContext.request.contextPath}/employees/new">Add Employee</a>
    <table border="1">
        <tr><th>ID</th><th>Name</th><th>Email</th><th>Actions</th></tr>
        <c:forEach var="emp" items="${employees}">
            <tr>
                <td>${emp.id}</td>
                <td>${emp.name}</td>
                <td>${emp.email}</td>
                <td>
                    <a href="${pageContext.request.contextPath}/employees/edit/${emp.id}">Edit</a>
                    <a href="${pageContext.request.contextPath}/employees/delete/${emp.id}">Delete</a>
                </td>
            </tr>
        </c:forEach>
    </table>
</body>
</html>
