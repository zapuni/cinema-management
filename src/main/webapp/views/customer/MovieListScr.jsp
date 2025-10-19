<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<html>
<body>

<h2 style="text-align: center;">Select Movie</h2>

<h4>Movie List (Now Showing)</h4>
<table border="1">
    <thead>
    <tr>
        <th>id</th>
        <th>Title</th>
        <th>Genre</th>
        <th>Director</th>
        <th>Duration</th>
        <th>Age Limit</th>
        <th>Rating</th>
        <th></th>
    </tr>
    </thead>
    <tbody>
    <c:forEach items="${listMovie}" var="movie">
        <tr>
            <td><c:out value="${movie.id}"/></td>
            <td><c:out value="${movie.title}"/></td>
            <td><c:out value="${movie.genre}"/></td>
            <td><c:out value="${movie.director}"/></td>
            <td><c:out value="${movie.duration}"/>m</td>
            <td><c:out value="${movie.ageLimit}"/></td>
            <td><c:out value="${movie.rating}"/></td>
            <td>
                <c:url var="stUrl" value="/showtimes">
                    <c:param name="movieId" value="${movie.id}"/>
                    <c:param name="title" value="${movie.title}"/>
                    <c:param name="genre" value="${movie.genre}"/>
                    <c:param name="director" value="${movie.director}"/>
                    <c:param name="duration" value="${movie.duration}"/>
                </c:url>
                <a href="${stUrl}">Select</a>
            </td>
        </tr>
    </c:forEach>
    </tbody>
</table>

<br>
<a href="${pageContext.request.contextPath}/customer/home" class="return-btn">Return</a>

</body>
</html>
