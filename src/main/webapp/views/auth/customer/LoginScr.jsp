<%@ page contentType="text/html; charset=UTF-8" %>
<html>
<body>
<h2>Customer Login</h2>
<form method="post" action="${pageContext.request.contextPath}/customer/login-submit">
    Phone: <input name="phone" required/><br/>
    Password: <input type="password" name="password" required/><br/>
    <button type="submit">Login</button>
    <a href="${pageContext.request.contextPath}/customer/register">Register</a>
    <div style="color:red">${error}</div>
    <div style="color:green">${message}</div>
</form>
</body>
</html>


