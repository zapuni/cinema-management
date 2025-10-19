<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<body>
<h2 style="text-align: center;">Confirmation</h2>
<div>
  <div><strong>${movieTitle}</strong>, ${movieGenre}, ${movieDirector}, ${movieDuration} mins</div>
  <div>${showDate}, ${startHour}h-${endHour}h, ${theaterName}</div>
  <div>${selectedSeatSummary}</div>
</div>
<form method="post" action="${pageContext.request.contextPath}/payment">
  <div>
    Loyalty Card: <input name="cardCode" value="${param.cardCode}"/>
    <button type="submit" formaction="${pageContext.request.contextPath}/confirm">Apply Card</button>
    <c:if test="${not empty card}">
      <span style="margin-left: 10px;">
        Tier: <strong>${card.tier}</strong>, Points: <strong>${card.points}</strong>, Discount: <strong>${discountPercent}%</strong>
      </span>
    </c:if>
  </div>
  <input type="hidden" name="showtimeId" value="${param.showtimeId}"/>
  <c:forEach items="${paramValues.seatId}" var="sid">
    <input type="hidden" name="seatId" value="${sid}"/>
    <input type="hidden" name="seatLabel_${sid}" value="${param['seatLabel_'.concat(sid)]}"/>
    <input type="hidden" name="seatPrice_${sid}" value="${param['seatPrice_'.concat(sid)]}"/>
  </c:forEach>
  <input type="hidden" name="title" value="${movieTitle}"/>
  <input type="hidden" name="genre" value="${movieGenre}"/>
  <input type="hidden" name="director" value="${movieDirector}"/>
  <input type="hidden" name="duration" value="${movieDuration}"/>
  <input type="hidden" name="showDate" value="${showDate}"/>
  <input type="hidden" name="startHour" value="${startHour}"/>
  <input type="hidden" name="endHour" value="${endHour}"/>
  <input type="hidden" name="theaterName" value="${theaterName}"/>
  <br/>
  <div>Ticket Price: ${ticketPrice}</div>
  <div>VAT(10%): ${vatAmount}</div>
  <div>Discount: ${discountAmount}</div>
  <div>Total: ${totalAmount}</div>
  <input type="hidden" name="amount" value="${totalAmount}"/>
  <br/>
  <input type="hidden" name="action" value="showPayment"/>
  <input type="hidden" name="discountAmount" value="${discountAmount}"/>
  <button type="submit">Confirm</button>
</form>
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
<a href="${seatUrl}">Return</a>
</body>
</html>


