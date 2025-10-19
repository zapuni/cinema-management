<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<body>
<h2 style="text-align: center;">Select Showtime</h2>
<div>
  <strong>${movieTitle}</strong>, ${movieGenre}, ${movieDirector}, ${movieDuration} mins <br>
  <br/>
</div>
<div>
    Showtime for <strong>${movieTitle}</strong><br>
</div>
<table border="1">
  <tr>
    <th>Showtime</th><th>Start time</th><th>Theater</th><th>Date</th><th>Room Type</th><th>Available seats</th><th>Action</th>
  </tr>
  <c:forEach items="${listShowtime}" var="st">
    <tr>
      <td>${st.startTime.hour}h-${st.endTime.hour}h</td>
      <td>${st.startTime.hour}</td>
      <td>${st.theater.name}</td>
      <td>${st.startTime.toLocalDate()}</td>
      <td>2D</td>
      <td>${st.availableSeats}</td>
      <td>
        <c:url var="seatUrl" value="/seats">
          <c:param name="showtimeId" value="${st.id}"/>
          <c:param name="movieId" value="${param.movieId}"/>
          <c:param name="title" value="${movieTitle}"/>
          <c:param name="genre" value="${movieGenre}"/>
          <c:param name="director" value="${movieDirector}"/>
          <c:param name="duration" value="${movieDuration}"/>
          <c:param name="showDate" value="${st.startTime.toLocalDate()}"/>
          <c:param name="startHour" value="${st.startTime.hour}"/>
          <c:param name="endHour" value="${st.endTime.hour}"/>
          <c:param name="theaterName" value="${st.theater.name}"/>
        </c:url>
        <a href="${seatUrl}">Select</a>
      </td>
    </tr>
  </c:forEach>
</table>
<a href="${pageContext.request.contextPath}/movies">Return</a>
</body>
</html>


