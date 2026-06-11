<%--&lt;%&ndash;--%>
<%--  Book Room - Customer Booking Form--%>
<%--&ndash;%&gt;--%>
<%--<%@ page contentType="text/html;charset=UTF-8" language="java" %>--%>
<%--<%@ taglib prefix="c" uri="jakarta.tags.core" %>--%>
<%--<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>--%>

<%--<%@ include file="/WEB-INF/views/common/header.jsp" %>--%>
<%--<%@ include file="/WEB-INF/views/common/customer-sidebar.jsp" %>--%>

<%--<h2>Book Room</h2>--%>

<%--<c:if test="${not empty errorMessage}">--%>
<%--  <div style="background-color: #ffcccc; border: 1px solid #ff0000; padding: 10px; margin-bottom: 15px; color: #cc0000;">--%>
<%--    <strong>Error:</strong> ${errorMessage}--%>
<%--  </div>--%>
<%--</c:if>--%>

<%--<c:if test="${empty rooms}">--%>
<%--  <p style="color: #cc0000; font-weight: bold;">--%>
<%--    No available rooms at the moment. Please try again later.--%>
<%--  </p>--%>
<%--</c:if>--%>

<%--<c:if test="${not empty rooms}">--%>

<%--  <form method="post"--%>
<%--        action="${pageContext.request.contextPath}/customer/booking"--%>
<%--        onsubmit="return validateBookingForm()">--%>

<%--    <label>Select Room</label>--%>
<%--    <select name="roomId" required>--%>
<%--      <option value="">-- Select a Room --</option>--%>
<%--      <c:forEach var="room"--%>
<%--                 items="${rooms}">--%>
<%--        <option value="${room.roomId}">--%>
<%--          ${room.roomNumber} - ${room.roomType} ($<fmt:formatNumber value="${room.price}" maxFractionDigits="2"/>)--%>
<%--        </option>--%>
<%--      </c:forEach>--%>
<%--    </select>--%>

<%--    <br><br>--%>

<%--    <label>Check-In Date (Today or Later)</label>--%>
<%--    <input type="date"--%>
<%--           id="checkInDate"--%>
<%--           name="checkInDate"--%>
<%--           required>--%>

<%--    <br><br>--%>

<%--    <label>Check-Out Date (After Check-In)</label>--%>
<%--    <input type="date"--%>
<%--           id="checkOutDate"--%>
<%--           name="checkOutDate"--%>
<%--           required>--%>

<%--    <br><br>--%>

<%--    <p style="background-color: #ffffcc; padding: 10px; border-left: 4px solid #ffcc00;">--%>
<%--      <strong>Note:</strong> The total payment amount will be calculated as: <br/>--%>
<%--      <strong>Room Price × Number of Nights</strong>--%>
<%--      <br/>--%>
<%--      A payment record will be automatically generated after booking confirmation.--%>
<%--    </p>--%>

<%--    <br>--%>

<%--    <button type="submit" style="padding: 10px 20px; font-size: 16px; background-color: #4CAF50; color: white; border: none; cursor: pointer;">--%>
<%--      Book Room--%>
<%--    </button>--%>

<%--  </form>--%>

<%--</c:if>--%>

<%--<script>--%>
<%--  function validateBookingForm() {--%>

<%--    var checkInDate = document.getElementById('checkInDate').value;--%>
<%--    var checkOutDate = document.getElementById('checkOutDate').value;--%>

<%--    if (!checkInDate || !checkOutDate) {--%>
<%--      alert('Please select both check-in and check-out dates');--%>
<%--      return false;--%>
<%--    }--%>

<%--    var today = new Date();--%>
<%--    today.setHours(0, 0, 0, 0);--%>

<%--    var checkIn = new Date(checkInDate);--%>
<%--    var checkOut = new Date(checkOutDate);--%>

<%--    if (checkIn < today) {--%>
<%--      alert('Check-in date cannot be in the past');--%>
<%--      return false;--%>
<%--    }--%>

<%--    if (checkOut <= checkIn) {--%>
<%--      alert('Check-out date must be after check-in date');--%>
<%--      return false;--%>
<%--    }--%>

<%--    return true;--%>
<%--  }--%>
<%--</script>--%>

<%--<%@ include file="/WEB-INF/views/common/footer.jsp" %>--%>






<%--
  Book Room - Customer Booking Form
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>

<%@ include file="/WEB-INF/views/common/header.jsp" %>
<%@ include file="/WEB-INF/views/common/navbar.jsp" %>

<div class="page-wrapper">

  ```
  <%@ include file="/WEB-INF/views/common/customer-sidebar.jsp" %>

  <div class="main-content">

    <div class="page-header">
      <h1>Book a Room</h1>
    </div>

    <div class="welcome-banner">

      <div>

        <h2>Reserve Your Stay</h2>

        <p>
          Select an available room and choose your stay dates.
        </p>

      </div>

      <div class="banner-icon">
        🏨
      </div>

    </div>

    <c:if test="${not empty errorMessage}">

      <div class="alert alert-error">

          ${errorMessage}

      </div>

    </c:if>

    <c:if test="${empty rooms}">

      <div class="alert alert-warning">

        No available rooms at the moment.
        Please try again later.

      </div>

    </c:if>

    <c:if test="${not empty rooms}">

      <div class="card">

        <div class="card-header">
          <h3>Booking Form</h3>
        </div>

        <div class="card-body">

          <form method="post"
                action="${pageContext.request.contextPath}/customer/booking"
                onsubmit="return validateBookingForm()">

            <div class="form-group">

              <label>Select Room</label>

              <select name="roomId" required>

                <option value="">
                  -- Select a Room --
                </option>

                <c:forEach var="room"
                           items="${rooms}">

                  <option value="${room.roomId}">

                      ${room.roomNumber}
                    -
                      ${room.roomType}
                    ($<fmt:formatNumber
                          value="${room.price}"
                          maxFractionDigits="2"/>)

                  </option>

                </c:forEach>

              </select>

            </div>

            <div class="form-row">

              <div class="form-group">

                <label>Check-In Date</label>

                <input type="date"
                       id="checkInDate"
                       name="checkInDate"
                       required>

              </div>

              <div class="form-group">

                <label>Check-Out Date</label>

                <input type="date"
                       id="checkOutDate"
                       name="checkOutDate"
                       required>

              </div>

            </div>

            <div class="alert alert-warning">

              <strong>Booking Note:</strong>

              Total Amount =
              Room Price × Number of Nights

              <br>

              Payment record will be automatically generated after booking.

            </div>

            <button type="submit"
                    class="btn btn-primary">

              Book Room

            </button>

          </form>

        </div>

      </div>

    </c:if>

  </div>
  ```

</div>

<script>

  function validateBookingForm() {

    var checkInDate =
            document.getElementById('checkInDate').value;

    var checkOutDate =
            document.getElementById('checkOutDate').value;

    if (!checkInDate || !checkOutDate) {

      alert(
              'Please select both check-in and check-out dates'
      );

      return false;
    }

    var today = new Date();

    today.setHours(0,0,0,0);

    var checkIn =
            new Date(checkInDate);

    var checkOut =
            new Date(checkOutDate);

    if (checkIn < today) {

      alert(
              'Check-in date cannot be in the past'
      );

      return false;
    }

    if (checkOut <= checkIn) {

      alert(
              'Check-out date must be after check-in date'
      );

      return false;
    }

    return true;
  }

</script>

<%@ include file="/WEB-INF/views/common/footer.jsp" %>
