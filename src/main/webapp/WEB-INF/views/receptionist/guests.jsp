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

<%--<h2>Guest Management</h2>--%>

<%--<table border="1">--%>

<%--  <tr>--%>

<%--    <th>ID</th>--%>
<%--    <th>First Name</th>--%>
<%--    <th>Last Name</th>--%>
<%--    <th>Email</th>--%>
<%--    <th>Phone</th>--%>

<%--  </tr>--%>

<%--  <c:forEach var="customer"--%>
<%--             items="${customers}">--%>

<%--    <tr>--%>

<%--      <td>${customer.customerId}</td>--%>

<%--      <td>${customer.firstName}</td>--%>

<%--      <td>${customer.lastName}</td>--%>

<%--      <td>${customer.email}</td>--%>

<%--      <td>${customer.phone}</td>--%>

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

  <%@ include file="/WEB-INF/views/common/receptionist-sidebar.jsp" %>

  <div class="main-content">

    <div class="page-header">

      <h1>Guest Management</h1>

    </div>

    <div class="card">

      <div class="card-header">

        <h3>Registered Guests</h3>

      </div>

      <div class="card-body">

        <div class="table-wrapper">

          <table>

            <thead>

            <tr>

              <th>ID</th>
              <th>First Name</th>
              <th>Last Name</th>
              <th>Email</th>
              <th>Phone</th>

            </tr>

            </thead>

            <tbody>

            <c:forEach var="customer"
                       items="${customers}">

              <tr>

                <td>${customer.customerId}</td>

                <td>${customer.firstName}</td>

                <td>${customer.lastName}</td>

                <td>${customer.email}</td>

                <td>${customer.phone}</td>

              </tr>

            </c:forEach>

            </tbody>

          </table>

        </div>

        <c:if test="${empty customers}">

          <p style="margin-top:20px;">
            No guests found.
          </p>

        </c:if>

      </div>

    </div>

  </div>

</div>

<%@ include file="/WEB-INF/views/common/footer.jsp" %>