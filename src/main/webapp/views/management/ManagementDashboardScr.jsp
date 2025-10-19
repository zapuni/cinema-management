<%@ page contentType="text/html; charset=UTF-8" %>
<html>
<body>
<h2>Management Dashboard</h2>
<form action="${pageContext.request.contextPath}/movie" method="get">
  <button type="submit">Movie Management</button>
  <input type="hidden" name="action" value="list" />
  <input type="hidden" name="context" value="management" />
</form>
</body>
</html>


