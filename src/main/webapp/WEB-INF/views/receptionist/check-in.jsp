<%--&lt;%&ndash;--%>
<%--  Created by IntelliJ IDEA.--%>
<%--  User: Avinash Raj--%>
<%--  Date: 31-05-2026--%>
<%--  Time: 15:41--%>
<%--  To change this template use File | Settings | File Templates.--%>
<%--&ndash;%&gt;--%>
<%--<%@ page contentType="text/html;charset=UTF-8" language="java" %>--%>

<%--<%@ include file="/WEB-INF/views/common/header.jsp" %>--%>
<%--<%@ include file="/WEB-INF/views/common/navbar.jsp" %>--%>
<%--<%@ include file="/WEB-INF/views/common/receptionist-sidebar.jsp" %>--%>

<%--<h2>Guest Check-In</h2>--%>

<%--<form method="post"--%>
<%--      action="${pageContext.request.contextPath}/receptionist/check-in">--%>

<%--  <label>Booking ID</label>--%>

<%--  <input type="number"--%>
<%--         name="bookingId"--%>
<%--         required>--%>

<%--  <br><br>--%>

<%--  <button type="submit">--%>
<%--    Check In--%>
<%--  </button>--%>

<%--</form>--%>

<%--<%@ include file="/WEB-INF/views/common/footer.jsp" %>--%>





<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%@ include file="/WEB-INF/views/common/header.jsp" %>
<%@ include file="/WEB-INF/views/common/navbar.jsp" %>

<div class="page-wrapper">

  <%@ include file="/WEB-INF/views/common/receptionist-sidebar.jsp" %>

  <div class="main-content">

    <div class="card">

      <div class="card-header">
        <h3>Guest Check-In</h3>
      </div>

      <div class="card-body">

        <form method="post"
              action="${pageContext.request.contextPath}/receptionist/check-in">

          <div class="form-group">

            <label>Booking ID</label>

            <input type="number"
                   name="bookingId"
                   required>

          </div>

          <button type="submit"
                  class="btn btn-primary">

            Check In

          </button>

        </form>

      </div>

    </div>

  </div>

</div>

<%@ include file="/WEB-INF/views/common/footer.jsp" %>