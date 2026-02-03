<html>
<body>
    <h2>Department Form</h2>
    <form action="${pageContext.request.contextPath}/departments" method="post">
        <input type="hidden" name="id" value="${department.id}" />
        Name: <input type="text" name="name" value="${department.name}" /><br/>
        <input type="submit" value="Save" />
    </form>
</body>
</html>
