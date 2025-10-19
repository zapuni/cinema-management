<%@ page contentType="text/html; charset=UTF-8" %>
<html>
<body>
<h2>Customer Register</h2>
<form method="post" action="${pageContext.request.contextPath}/customer/register-submit">
    Name: <input name="name" required/><br/>
    Email: <input type="email" name="email" required/><br/>
    Phone: <input name="phone" required/><br/>
    Password: <input type="password" name="password" required/><br/>
    <button type="submit">Register</button>
    <a href="${pageContext.request.contextPath}/customer/login">Login</a>
    <div style="color:red">${error}</div>
</form>
</body>
</html>


