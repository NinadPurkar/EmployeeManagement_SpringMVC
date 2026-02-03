<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Employee Management - Home</title>
</head>
<body>
    <h1>Welcome to Employee Management System</h1>
    <p>This is the home page served directly by Tomcat as the welcome file.</p>

    <!-- Navigation links (will connect to controllers later) -->
    <ul>
        <li><a href="${pageContext.request.contextPath}/employees">List Employees</a></li>
        <li><a href="${pageContext.request.contextPath}/departments">Add Employee</a></li>
    </ul>
</body>
</html>
