<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<body>
    <h2>Department List</h2>
    <a href="${pageContext.request.contextPath}/departments/new">Add Department</a>
    <table border="1">
        <tr><th>ID</th><th>Name</th><th>Actions</th></tr>
        <c:forEach var="dept" items="${departments}">
            <tr>
                <td>${dept.id}</td>
                <td>${dept.name}</td>
                <td>
                    <a href="${pageContext.request.contextPath}/departments/edit/${dept.id}">Edit</a>
                    <a href="${pageContext.request.contextPath}/departments/delete/${dept.id}">Delete</a>
                </td>
            </tr>
        </c:forEach>
    </table>
</body>
</html>
