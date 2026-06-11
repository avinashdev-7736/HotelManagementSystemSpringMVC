<%--&lt;%&ndash;--%>
<%--  Created by IntelliJ IDEA.--%>
<%--  User: Avinash Raj--%>
<%--  Date: 31-05-2026--%>
<%--  Time: 15:39--%>
<%--  To change this template use File | Settings | File Templates.--%>
<%--&ndash;%&gt;--%>
<%--<%@ taglib prefix="c"--%>
<%--           uri="jakarta.tags.core" %>--%>
<%--<%@ taglib prefix="fmt"--%>
<%--           uri="jakarta.tags.fmt" %>--%>

<%--<%@ include file="/WEB-INF/views/common/header.jsp" %>--%>

<%--<h2>My Bookings</h2>--%>

<%--<c:if test="${not empty param.error}">--%>
<%--  <div style="background-color: #ffcccc; border: 1px solid #ff0000; padding: 10px; margin-bottom: 15px; color: #cc0000;">--%>
<%--    <strong>Error:</strong> ${param.error}--%>
<%--  </div>--%>
<%--</c:if>--%>

<%--<c:if test="${not empty errorMessage}">--%>
<%--  <div style="background-color: #ffcccc; border: 1px solid #ff0000; padding: 10px; margin-bottom: 15px; color: #cc0000;">--%>
<%--    <strong>Error:</strong> ${errorMessage}--%>
<%--  </div>--%>
<%--</c:if>--%>

<%--<c:if test="${not empty successMessage}">--%>
<%--  <div style="background-color: #ccffcc; border: 1px solid #00cc00; padding: 10px; margin-bottom: 15px; color: #009900;">--%>
<%--    <strong>Success!</strong> ${successMessage}--%>
<%--  </div>--%>
<%--</c:if>--%>

<%--<table border="1" style="width: 100%; border-collapse: collapse;">--%>

<%--  <tr style="background-color: #f2f2f2;">--%>

<%--    <th style="padding: 10px;">ID</th>--%>
<%--    <th style="padding: 10px;">Room Number</th>--%>
<%--    <th style="padding: 10px;">Room Type</th>--%>
<%--    <th style="padding: 10px;">Check In</th>--%>
<%--    <th style="padding: 10px;">Check Out</th>--%>
<%--    <th style="padding: 10px;">Total Amount</th>--%>
<%--    <th style="padding: 10px;">Booking Status</th>--%>
<%--    <th style="padding: 10px;">Action</th>--%>

<%--  </tr>--%>

<%--  <c:forEach var="booking"--%>
<%--             items="${bookings}">--%>

<%--    <tr style="border-bottom: 1px solid #ddd;">--%>

<%--      <td style="padding: 10px;">--%>
<%--        ${booking.bookingId}--%>
<%--      </td>--%>

<%--      <td style="padding: 10px;">--%>
<%--        ${booking.room.roomNumber}--%>
<%--      </td>--%>

<%--      <td style="padding: 10px;">--%>
<%--        ${booking.room.roomType}--%>
<%--      </td>--%>

<%--      <td style="padding: 10px;">--%>
<%--        ${booking.checkInDate}--%>
<%--      </td>--%>

<%--      <td style="padding: 10px;">--%>
<%--        ${booking.checkOutDate}--%>
<%--      </td>--%>

<%--      <td style="padding: 10px;">--%>
<%--        <fmt:formatNumber value="${booking.calculateTotalAmount()}"--%>
<%--                          type="currency"--%>
<%--                          currencySymbol="$"/>--%>
<%--      </td>--%>

<%--      <td style="padding: 10px;">--%>
<%--        ${booking.bookingStatus}--%>
<%--      </td>--%>

<%--      <td style="padding: 10px;">--%>
<%--        <a href="${pageContext.request.contextPath}/customer/payment?bookingId=${booking.bookingId}"--%>
<%--           style="text-decoration: none; color: blue;">--%>
<%--          Pay / View Payment--%>
<%--        </a>--%>
<%--      </td>--%>

<%--    </tr>--%>

<%--  </c:forEach>--%>

<%--</table>--%>

<%--<c:if test="${empty bookings}">--%>
<%--  <p style="margin-top: 20px; color: #666;">--%>
<%--    You have no bookings yet.--%>
<%--    <a href="${pageContext.request.contextPath}/customer/booking">--%>
<%--      Make a booking now--%>
<%--    </a>--%>
<%--  </p>--%>
<%--</c:if>--%>

<%--<%@ include file="/WEB-INF/views/common/footer.jsp" %>--%>






<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%@ taglib prefix="c"
           uri="jakarta.tags.core" %>

<%@ taglib prefix="fmt"
           uri="jakarta.tags.fmt" %>

<%@ include file="/WEB-INF/views/common/header.jsp" %>
<%@ include file="/WEB-INF/views/common/navbar.jsp" %>

<div class="page-wrapper">

  ```
  <%@ include file="/WEB-INF/views/common/customer-sidebar.jsp" %>

  <div class="main-content">

    <div class="page-header">
      <h1>My Bookings</h1>
    </div>

    <div class="welcome-banner">

      <div>

        <h2>Booking History</h2>

        <p>
          View all your room reservations and payment status.
        </p>

      </div>

      <div class="banner-icon">
        📋
      </div>

    </div>

    <c:if test="${not empty param.error}">
      <div class="alert alert-error">
          ${param.error}
      </div>
    </c:if>

    <c:if test="${not empty errorMessage}">
      <div class="alert alert-error">
          ${errorMessage}
      </div>
    </c:if>

    <c:if test="${not empty successMessage}">
      <div class="alert alert-success">
          ${successMessage}
      </div>
    </c:if>

    <c:if test="${not empty bookings}">

      <div class="card">

        <div class="card-header">
          <h3>Booking Details</h3>
        </div>

        <div class="card-body">

          <div class="table-wrapper">

            <table>

              <thead>

              <tr>

                <th>ID</th>
                <th>Room No.</th>
                <th>Room Type</th>
                <th>Check In</th>
                <th>Check Out</th>
                <th>Total Amount</th>
                <th>Status</th>
                <th>Action</th>

              </tr>

              </thead>

              <tbody>

              <c:forEach var="booking"
                         items="${bookings}">

                <tr>

                  <td>
                      ${booking.bookingId}
                  </td>

                  <td>
                      ${booking.room.roomNumber}
                  </td>

                  <td>
                      ${booking.room.roomType}
                  </td>

                  <td>
                      ${booking.checkInDate}
                  </td>

                  <td>
                      ${booking.checkOutDate}
                  </td>

                  <td>

                    <fmt:formatNumber
                            value="${booking.calculateTotalAmount()}"
                            type="currency"
                            currencySymbol="$"/>

                  </td>

                  <td>

                                    <span class="badge badge-primary">
                                        ${booking.bookingStatus}
                                    </span>

                  </td>

                  <td>

                    <a href="${pageContext.request.contextPath}/customer/payment?bookingId=${booking.bookingId}"
                       class="btn btn-primary btn-sm">

                      Pay / View

                    </a>

                  </td>

                </tr>

              </c:forEach>

              </tbody>

            </table>

          </div>

        </div>

      </div>

    </c:if>

    <c:if test="${empty bookings}">

      <div class="card">

        <div class="card-body">

          <p>

            You have no bookings yet.

          </p>

          <br>

          <a href="${pageContext.request.contextPath}/customer/booking"
             class="btn btn-primary">

            Book Your First Room

          </a>

        </div>

      </div>

    </c:if>

  </div>
  ```

</div>

<%@ include file="/WEB-INF/views/common/footer.jsp" %>

