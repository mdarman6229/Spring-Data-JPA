<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Welcome to App</title>
</head>
<body>
    <h2>WELCOME TO FIRST APPLICATION ! </h2>

    <p>
        Hello : ${ob.userName} <br/>
        Your course is : ${ob.userRole}
    </p>

    <table border="1">
        <tr>
            <th>ID</th>
            <th>NAME</th>
            <th>ROLE</th>
        </tr>

        <c:forEach var="ob" items="${listObj}">
            <tr>
                <td>${ob.userId}</td>
                <td>${ob.userName}</td>
                <td>${ob.userRole}</td>
            </tr>
        </c:forEach>

    </table>
</body>
</html>
