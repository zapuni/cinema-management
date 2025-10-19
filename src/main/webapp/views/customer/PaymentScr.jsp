<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<body>
<h2 style="text-align: center;">Payment</h2>
<div>
  <div><strong>${movieTitle}</strong>, ${movieGenre}, ${movieDirector}, ${movieDuration} mins</div>
  <div>${showDate}, ${startHour}h-${endHour}h, ${theaterName}</div>
  <div>${selectedSeatSummary}</div>
  <div><strong>Total Amount: ${totalAmount} VND</strong></div>
</div>
<br/>
<form method="post" action="${pageContext.request.contextPath}/payment">
  <c:forEach items="${paramValues.seatId}" var="sid">
    <input type="hidden" name="seatId" value="${sid}"/>
    <input type="hidden" name="seatLabel_${sid}" value="${param['seatLabel_'.concat(sid)]}"/>
    <input type="hidden" name="seatPrice_${sid}" value="${param['seatPrice_'.concat(sid)]}"/>
  </c:forEach>
  <input type="hidden" name="showtimeId" value="${param.showtimeId}"/>
  <input type="hidden" name="amount" value="${totalAmount}"/>
  <input type="hidden" name="discountAmount" value="${param.discountAmount}"/>
  <input type="hidden" name="title" value="${movieTitle}"/>
  <input type="hidden" name="genre" value="${movieGenre}"/>
  <input type="hidden" name="director" value="${movieDirector}"/>
  <input type="hidden" name="duration" value="${movieDuration}"/>
  <input type="hidden" name="showDate" value="${showDate}"/>
  <input type="hidden" name="startHour" value="${startHour}"/>
  <input type="hidden" name="endHour" value="${endHour}"/>
  <input type="hidden" name="theaterName" value="${theaterName}"/>
  
  <label>Payment method:</label>
  <select name="paymentMethod">
    <option>BANK</option>
    <option>MOMO</option>
    <option>VNPAY</option>
  </select>
  <br/><br/>
  <button type="submit">Pay</button>
  <a href="${pageContext.request.contextPath}/confirm">Return</a>
</form>
</body>
</html>


