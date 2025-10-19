<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<body>
<h2>Cinema Home</h2>
<ul>
<%--  <li><a href="/movie">Management: Movie Management</a></li>--%>
<%--  <li><a href="/movie">Customer: Buy Ticket (start by selecting movie)</a></li>--%>
    <li><a href="${pageContext.request.contextPath}/customer/login">Customer Login</a></li>
    <li><a href="${pageContext.request.contextPath}/customer/register"> Customer Register</a></li>
    <li><a href="${pageContext.request.contextPath}/staff/login">Staff Login</a></li>
</ul>
</body>
</html>
