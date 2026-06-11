<%--&lt;%&ndash;--%>
<%--  Created by IntelliJ IDEA.--%>
<%--  User: Avinash Raj--%>
<%--  Date: 31-05-2026--%>
<%--  Time: 15:33--%>
<%--  To change this template use File | Settings | File Templates.--%>
<%--&ndash;%&gt;--%>
<%--<%@ taglib prefix="c"--%>
<%--           uri="jakarta.tags.core" %>--%>

<%--<%@ include file="/WEB-INF/views/common/header.jsp" %>--%>

<%--<h2>Booking Management</h2>--%>

<%--<table border="1">--%>

<%--  <tr>--%>

<%--    <th>ID</th>--%>
<%--    <th>Customer</th>--%>
<%--    <th>Room</th>--%>
<%--    <th>Check In</th>--%>
<%--    <th>Check Out</th>--%>
<%--    <th>Status</th>--%>

<%--  </tr>--%>

<%--  <c:forEach var="booking"--%>
<%--             items="${bookings}">--%>

<%--    <tr>--%>

<%--      <td>${booking.bookingId}</td>--%>
<%--      <td>--%>
<%--          ${booking.customer.firstName}--%>
<%--          ${booking.customer.lastName}--%>
<%--      </td>--%>
<%--      <td>${booking.room.roomNumber}</td>--%>
<%--      <td>${booking.checkInDate}</td>--%>
<%--      <td>${booking.checkOutDate}</td>--%>
<%--      <td>${booking.bookingStatus}</td>--%>

<%--    </tr>--%>

<%--  </c:forEach>--%>

<%--</table>--%>

<%--<%@ include file="/WEB-INF/views/common/footer.jsp" %>--%>






<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c"
           uri="jakarta.tags.core" %>

<%@ include file="/WEB-INF/views/common/header.jsp" %>
<%@ include file="/WEB-INF/views/common/navbar.jsp" %>

<div class="page-wrapper">

  ```
  <%@ include file="/WEB-INF/views/common/admin-sidebar.jsp" %>

  <div class="main-content">

    <div class="page-header">
      <h1>Booking Management</h1>
    </div>

    <div class="card">

      <div class="card-header">
        <h3>All Bookings</h3>
      </div>

      <div class="card-body">

        <c:if test="${not empty bookings}">

          <div class="table-wrapper">

            <table>

              <thead>

              <tr>

                <th>ID</th>
                <th>Customer</th>
                <th>Room</th>
                <th>Check In</th>
                <th>Check Out</th>
                <th>Status</th>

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
                      ${booking.customer.firstName}
                      ${booking.customer.lastName}
                  </td>

                  <td>
                      ${booking.room.roomNumber}
                  </td>

                  <td>
                      ${booking.checkInDate}
                  </td>

                  <td>
                      ${booking.checkOutDate}
                  </td>

                  <td>

                                    <span class="badge badge-primary">
                                        ${booking.bookingStatus}
                                    </span>

                  </td>

                </tr>

              </c:forEach>

              </tbody>

            </table>

          </div>

        </c:if>

        <c:if test="${empty bookings}">

          <p>
            No bookings found.
          </p>

        </c:if>

      </div>

    </div>

  </div>
  ```

</div>

<%@ include file="/WEB-INF/views/common/footer.jsp" %>
