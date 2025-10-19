<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head>
  <style>
    .ticket-container {
      border: 2px solid #333;
      padding: 20px;
      max-width: 600px;
      margin: 20px auto;
      background-color: #f9f9f9;
    }
    .ticket-item {
      border-bottom: 1px dashed #999;
      padding: 10px 0;
    }
    .ticket-item:last-child {
      border-bottom: none;
    }
  </style>
</head>
<body>
<h2 style="text-align: center;">E-Tickets</h2>

<div class="ticket-container">
  <div><strong>Movie Information:</strong></div>
  <div><strong>${movieTitle}</strong>, ${movieGenre}, ${movieDirector}, ${movieDuration} mins</div>
  <div>${showDate}, ${startHour}h-${endHour}h, ${theaterName}</div>
  <br/>
  
  <div><strong>Tickets (${ticketIdList.size()}):</strong></div>
  <c:forEach items="${ticketIdList}" var="ticketId" varStatus="status">
    <div class="ticket-item">
      <div><strong>Ticket #${status.index + 1}</strong></div>
      <div>Ticket ID: <strong>${ticketId}</strong></div>
      <div>Seat: <strong>${seatLabels[status.index]}</strong></div>
      <div>Price: <strong>${pricePerSeat} VND</strong></div>
    </div>
  </c:forEach>
  
  <br/>
  <div style="border-top: 2px solid #333; padding-top: 10px;">
    <strong>Total Amount: ${totalAmount} VND</strong>
  </div>
</div>

<div style="text-align: center; margin-top: 20px;">
  <button onclick="window.print()">Print Tickets</button>
  <a href="${pageContext.request.contextPath}/">Return Home</a>
</div>
</body>
</html>


