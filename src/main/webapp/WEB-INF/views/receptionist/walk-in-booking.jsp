<%--&lt;%&ndash;--%>
<%--  Created by IntelliJ IDEA.--%>
<%--  User: Avinash Raj--%>
<%--  Date: 31-05-2026--%>
<%--  Time: 15:42--%>
<%--  To change this template use File | Settings | File Templates.--%>
<%--&ndash;%&gt;--%>
<%--<%@ page contentType="text/html;charset=UTF-8" language="java" %>--%>
<%--<%@ taglib prefix="c"--%>
<%--           uri="jakarta.tags.core" %>--%>

<%--<%@ include file="/WEB-INF/views/common/header.jsp" %>--%>
<%--<%@ include file="/WEB-INF/views/common/navbar.jsp" %>--%>
<%--<%@ include file="/WEB-INF/views/common/receptionist-sidebar.jsp" %>--%>

<%--<h2>Walk-In Booking</h2>--%>

<%--<form method="post"--%>
<%--      action="${pageContext.request.contextPath}/receptionist/walk-in-booking">--%>

<%--  <label>Customer</label>--%>

<%--  <select name="customerId">--%>

<%--    <c:forEach var="customer"--%>
<%--               items="${customers}">--%>

<%--      <option value="${customer.customerId}">--%>
<%--          ${customer.firstName}--%>
<%--          ${customer.lastName}--%>
<%--      </option>--%>

<%--    </c:forEach>--%>

<%--  </select>--%>

<%--  <br><br>--%>

<%--  <label>Room</label>--%>

<%--  <select name="roomId">--%>

<%--    <c:forEach var="room"--%>
<%--               items="${rooms}">--%>

<%--      <option value="${room.roomId}">--%>
<%--          ${room.roomNumber}--%>
<%--      </option>--%>

<%--    </c:forEach>--%>

<%--  </select>--%>

<%--  <br><br>--%>

<%--  <label>Check In Date</label>--%>

<%--  <input type="date"--%>
<%--         name="checkInDate"--%>
<%--         required>--%>

<%--  <br><br>--%>

<%--  <label>Check Out Date</label>--%>

<%--  <input type="date"--%>
<%--         name="checkOutDate"--%>
<%--         required>--%>

<%--  <br><br>--%>

<%--  <button type="submit">--%>
<%--    Create Booking--%>
<%--  </button>--%>

<%--</form>--%>

<%--<%@ include file="/WEB-INF/views/common/footer.jsp" %>--%>




<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c"
           uri="jakarta.tags.core" %>

<%@ include file="/WEB-INF/views/common/header.jsp" %>
<%@ include file="/WEB-INF/views/common/navbar.jsp" %>

<div class="page-wrapper">

  <%@ include file="/WEB-INF/views/common/receptionist-sidebar.jsp" %>

  <div class="main-content">

    <div class="card">

      <div class="card-header">
        <h3>Walk-In Booking</h3>
      </div>

      <div class="card-body">

        <form method="post"
              action="${pageContext.request.contextPath}/receptionist/walk-in-booking">

          <div class="form-group">

            <label>Customer</label>

            <select name="customerId" required>

              <c:forEach var="customer"
                         items="${customers}">

                <option value="${customer.customerId}">
                    ${customer.firstName}
                    ${customer.lastName}
                </option>

              </c:forEach>

            </select>

          </div>

          <div class="form-group">

            <label>Room</label>

            <select name="roomId" required>

              <c:forEach var="room"
                         items="${rooms}">

                <option value="${room.roomId}">
                    ${room.roomNumber}
                </option>

              </c:forEach>

            </select>

          </div>

          <div class="form-group">

            <label>Check-In Date</label>

            <input type="date"
                   name="checkInDate"
                   required>

          </div>

          <div class="form-group">

            <label>Check-Out Date</label>

            <input type="date"
                   name="checkOutDate"
                   required>

          </div>

          <button type="submit"
                  class="btn btn-primary">

            Create Booking

          </button>

        </form>

      </div>

    </div>

  </div>

</div>

<%@ include file="/WEB-INF/views/common/footer.jsp" %>
