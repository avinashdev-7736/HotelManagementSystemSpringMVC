<%--&lt;%&ndash;--%>
<%--  Created by IntelliJ IDEA.--%>
<%--  User: Avinash Raj--%>
<%--  Date: 31-05-2026--%>
<%--  Time: 15:34--%>
<%--  To change this template use File | Settings | File Templates.--%>
<%--&ndash;%&gt;--%>
<%--<%@ include file="/WEB-INF/views/common/header.jsp" %>--%>

<%--<h2>Reports</h2>--%>

<%--<ul>--%>

<%--  <li>--%>
<%--    Booking Report--%>
<%--  </li>--%>

<%--  <li>--%>
<%--    Payment Report--%>
<%--  </li>--%>

<%--  <li>--%>
<%--    Room Report--%>
<%--  </li>--%>

<%--</ul>--%>

<%--<%@ include file="/WEB-INF/views/common/footer.jsp" %>--%>






<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%@ taglib prefix="c"
           uri="jakarta.tags.core" %>

<%@ include file="/WEB-INF/views/common/header.jsp" %>
<%@ include file="/WEB-INF/views/common/navbar.jsp" %>

<div class="page-wrapper">

  <%@ include file="/WEB-INF/views/common/admin-sidebar.jsp" %>

  <div class="main-content">

    <div class="page-header">
      <h1>Reports Dashboard</h1>
    </div>

    <div class="welcome-banner">

      <div>

        <h2>Hotel Analytics Dashboard</h2>

        <p>
          View booking statistics, room occupancy,
          payment information and revenue reports.
        </p>

      </div>

      <div class="banner-icon">
        📊
      </div>

    </div>

    <!-- Statistics Cards -->

    <div class="stats-grid">

      <div class="stat-card">

        <div class="stat-icon navy">
          🏨
        </div>

        <div class="stat-info">

          <div class="stat-value">
            ${totalRooms}
          </div>

          <div class="stat-label">
            Total Rooms
          </div>

        </div>

      </div>

      <div class="stat-card">

        <div class="stat-icon green">
          ✅
        </div>

        <div class="stat-info">

          <div class="stat-value">
            ${availableRooms}
          </div>

          <div class="stat-label">
            Available Rooms
          </div>

        </div>

      </div>

      <div class="stat-card">

        <div class="stat-icon amber">
          🛏️
        </div>

        <div class="stat-info">

          <div class="stat-value">
            ${occupiedRooms}
          </div>

          <div class="stat-label">
            Occupied Rooms
          </div>

        </div>

      </div>

      <div class="stat-card">

        <div class="stat-icon teal">
          📋
        </div>

        <div class="stat-info">

          <div class="stat-value">
            ${totalBookings}
          </div>

          <div class="stat-label">
            Total Bookings
          </div>

        </div>

      </div>

      <div class="stat-card">

        <div class="stat-icon navy">
          💳
        </div>

        <div class="stat-info">

          <div class="stat-value">
            ${totalPayments}
          </div>

          <div class="stat-label">
            Total Payments
          </div>

        </div>

      </div>

      <div class="stat-card">

        <div class="stat-icon green">
          ₹
        </div>

        <div class="stat-info">

          <div class="stat-value">
            ${totalRevenue}
          </div>

          <div class="stat-label">
            Total Revenue
          </div>

        </div>

      </div>

    </div>

    <br>

    <!-- Recent Bookings -->

    <div class="card">

      <div class="card-header">
        <h3>Booking Report</h3>
      </div>

      <div class="card-body">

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

                <td>${booking.bookingId}</td>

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

      </div>

    </div>

    <br>

    <!-- Payment Report -->

    <div class="card">

      <div class="card-header">
        <h3>Payment Report</h3>
      </div>

      <div class="card-body">

        <div class="table-wrapper">

          <table>

            <thead>

            <tr>

              <th>ID</th>
              <th>Booking ID</th>
              <th>Amount</th>
              <th>Date</th>
              <th>Status</th>

            </tr>

            </thead>

            <tbody>

            <c:forEach var="payment"
                       items="${payments}">

              <tr>

                <td>
                    ${payment.paymentId}
                </td>

                <td>
                    ${payment.booking.bookingId}
                </td>

                <td>
                    ${payment.amount}
                </td>

                <td>
                    ${payment.paymentDate}
                </td>

                <td>

                                <span class="badge badge-success">
                                    ${payment.paymentStatus}
                                </span>

                </td>

              </tr>

            </c:forEach>

            </tbody>

          </table>

        </div>

      </div>

    </div>

    <br>

    <!-- Room Report -->

    <div class="card">

      <div class="card-header">
        <h3>Room Report</h3>
      </div>

      <div class="card-body">

        <div class="table-wrapper">

          <table>

            <thead>

            <tr>

              <th>ID</th>
              <th>Room Number</th>
              <th>Type</th>
              <th>Price</th>
              <th>Status</th>

            </tr>

            </thead>

            <tbody>

            <c:forEach var="room"
                       items="${rooms}">

              <tr>

                <td>${room.roomId}</td>

                <td>${room.roomNumber}</td>

                <td>${room.roomType}</td>

                <td>${room.price}</td>

                <td>

                                <span class="badge badge-info">
                                    ${room.roomStatus}
                                </span>

                </td>

              </tr>

            </c:forEach>

            </tbody>

          </table>

        </div>

      </div>

    </div>

  </div>


</div>

<%@ include file="/WEB-INF/views/common/footer.jsp" %>

