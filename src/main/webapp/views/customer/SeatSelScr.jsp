<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<html>
<body>
<h2 style="text-align: center;">Select Seat</h2>
<div style="display: flex; justify-content: center; width: 100%;">
  <div style="text-align: center;"> <%-- Container để căn giữa toàn bộ nội dung --%>

    <div>
      <strong>${movieTitle}</strong>, ${movieGenre}, ${movieDirector}, ${movieDuration} mins
      <br/>
      ${showDate}, ${startHour}h-${endHour}h, ${theaterName}<br>
      <br/>
    </div>

    <div style="display: inline-block; text-align: left; width: 100%; text-indent: 10%;"> <%-- Căn trái so với bảng --%>
        Seat for showtime<br>
    </div>

    <form method="post" action="${pageContext.request.contextPath}/seats" style="display: inline-block;">
      <table border="1" id="seatTable">
        <tr>
          <th>Row/Number</th><th>1</th><th>2</th><th>3</th><th>4</th><th>5</th>
        </tr>
        <c:forEach items="${listSeat}" var="s" varStatus="vs">
          <c:if test="${vs.index % 5 == 0}">
            <tr>
              <th>${s.row}</th>
          </c:if>
          <td class="seatCell" data-initial="${s.status}" style="background-color:${s.status eq 'sold' ? '#f8a5a5' : (s.status eq 'selected' ? '#ffe599' : '#c1f0c1')};text-align:center;">
            <label>
              <input type="checkbox" class="seatChk" name="seatId" value="${s.id}" ${s.status ne 'available' ? 'disabled' : ''} data-label="${s.row}${s.number}" data-price="${s.price}" style="display: none;" /> <%-- Ẩn checkbox gốc, mang metadata --%>
              <input type="hidden" name="seatLabel_${s.id}" value="${s.row}${s.number}" />
              <input type="hidden" name="seatPrice_${s.id}" value="${s.price}" />
              ${s.row}${s.number}
            </label>
          </td>
          <c:if test="${vs.index % 5 == 4}">
            </tr>
          </c:if>
        </c:forEach>
      </table>

      <div style="display: flex; justify-content: flex-end; width: 100%;"> <%-- Căn phải so với bảng --%>
        <div style="font-style:italic;">
            Available (green), Sold (red)
        </div>
      </div>

      <input type="hidden" name="showtimeId" value="${param.showtimeId}" />
      <input type="hidden" name="title" value="${movieTitle}" />
      <input type="hidden" name="genre" value="${movieGenre}" />
      <input type="hidden" name="director" value="${movieDirector}" />
      <input type="hidden" name="duration" value="${movieDuration}" />
      <input type="hidden" name="showDate" value="${showDate}" />
      <input type="hidden" name="startHour" value="${startHour}" />
      <input type="hidden" name="endHour" value="${endHour}" />
      <input type="hidden" name="theaterName" value="${theaterName}" />
      <button type="submit">Select</button>
      <a href="${pageContext.request.contextPath}/showtimes?movieId=${param.movieId}&title=${movieTitle}&genre=${movieGenre}&director=${movieDirector}&duration=${movieDuration}">Return</a>
    </form>
    <script>
      (function(){
        var table = document.getElementById('seatTable');
        if(!table) return;
        var cells = table.getElementsByClassName('seatCell');
        for (var i = 0; i < cells.length; i++) {
          var cell = cells[i];
          var chk = cell.querySelector('.seatChk');
          if (!chk) continue;
          if (!chk.disabled) {
            // Sử dụng label để bắt sự kiện click thay vì checkbox
            var label = chk.parentElement;
            label.addEventListener('click', function(e){
              e.preventDefault(); // Ngăn hành vi mặc định
              var clickedChk = this.querySelector('.seatChk');
              var c = this.closest('.seatCell');

              // Toggle checkbox thủ công
              clickedChk.checked = !clickedChk.checked;

              // Logic đổi màu dựa trên trạng thái hiện tại của checkbox
              if (clickedChk.checked) { // Đã được check
                c.style.backgroundColor = '#fff3bf'; // light yellow currently selected
              } else { // Đã được uncheck
                c.style.backgroundColor = '#c1f0c1'; // back to green
              }
            });
          }
        }
      })();
    </script>
  </div>
</div>
</body>
</html>