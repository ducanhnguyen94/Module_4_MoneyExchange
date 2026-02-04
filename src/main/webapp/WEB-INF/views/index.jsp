<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head>
    <title>Money Exchange</title>
</head>
<body>
    <form action="<c:url value="/"/>" method="post">
    <span>Enter USD:</span>
    <input name="usd" placeholder="Enter here">
    <br>
    <button type="submit">Calculate</button>
    </form>
    <br>
    <span>VND:</span>
    <input name="vnd" value="${message}" placeholder="vnd">
</body>
</html>
