<html>
<body>
    <h2>Employee Form</h2>
    <form action="${pageContext.request.contextPath}/employees" method="post">
        <input type="hidden" name="id" value="${employee.id}" />
        Name: <input type="text" name="name" value="${employee.name}" /><br/>
        Email: <input type="text" name="email" value="${employee.email}" /><br/>
        <input type="submit" value="Save" />
    </form>
</body>
</html>
