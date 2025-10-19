<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<html>
<head>
    <title>Movie Management</title>
    <style>
        /*body { font-family: sans-serif; text-align: center; } !* Căn giữa toàn bộ nội dung *!*/
        /*h2 { text-align: center; }*/
        /*table { border-collapse: collapse; width: 90%; margin: 20px auto; } !* Căn giữa bảng *!*/
        /*th, td { border: 1px solid black; text-align: left; padding: 8px; }*/
        /*th { background-color: #f2f2f2; }*/
        .action-btn { padding: 5px 10px; text-decoration: none; color: black; border: 1px solid #ccc; }
        .view-btn { background-color: #90EE90; } /* LightGreen */
        .edit-btn { background-color: #FFD700; } /* Gold */
        .del-btn { background-color: #F08080; } /* LightCoral */
        .add-btn { display: inline-block; padding: 8px 12px; background-color: #B0E0E6; text-decoration: none; color: black; border: 1px solid black; }
        .return-btn { float: left; margin-left: 5%; margin-top: 20px; display: inline-block; padding: 8px 12px; border: 1px solid #ccc; text-decoration: none; color: black; background-color: #f0f0f0;}
        .table-header { display: flex; justify-content: space-between; align-items: center; width: 90%; margin: 0 auto; }
        .table-title { float: left; }
    </style>
</head>
<body>

    <h2>Movie Management</h2>

    <div class="table-header">
        <h4 class="table-title">Movie List</h4>
        <a href="${pageContext.request.contextPath}/movie?action=addForm" class="add-btn">+ Add movie</a>
    </div>

    <table border="1">
        <thead>
            <tr>
                <th>id</th>
                <th>Title</th>
                <th>Genre</th>
                <th>Director</th>
                <th>Status</th>
                <th>Release Date</th>
                <th colspan="3"></th> <%-- Gộp 3 cột cho View, Edit, Del --%>
            </tr>
        </thead>
        <tbody>
            <c:forEach items="${listMovie}" var="movie">
                <tr>
                    <td><c:out value="${movie.id}"/></td>
                    <td><c:out value="${movie.title}"/></td>
                    <td><c:out value="${movie.genre}"/></td>
                    <td><c:out value="${movie.director}"/></td>
                    <td><c:out value="${movie.status}"/></td>
                    <td><c:out value="${movie.releaseDate}"/></td>
                    <td style="text-align:center;">
                        <a href="movie?action=view&id=${movie.id}" class="action-btn view-btn">View</a>
                    </td>
                    <td style="text-align:center;">
                        <a href="movie?action=edit&id=${movie.id}" class="action-btn edit-btn">Edit</a>
                    </td>
                    <td style="text-align:center;">
                        <a href="movie?action=delete&id=${movie.id}" class="action-btn del-btn" onclick="return confirm('Are you sure you want to delete this movie?');">Del</a>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>

    <a href="${pageContext.request.contextPath}/views/management/ManagementDashboardScr.jsp" class="return-btn">Return</a>

</body>
</html>