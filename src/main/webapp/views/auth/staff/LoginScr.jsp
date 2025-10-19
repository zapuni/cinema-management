<%@ page contentType="text/html; charset=UTF-8" %>
<html>
<body>
<h2>Staff Login</h2>
<form method="post" action="${pageContext.request.contextPath}/staff/login-submit">
    Username: <input name="username" required/><br/>
    Password: <input type="password" name="password" required/><br/>
    <button type="submit">Login</button>
    <div style="color:red">${error}</div>
</form>
</body>
</html>


