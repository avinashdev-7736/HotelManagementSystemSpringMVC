<%--&lt;%&ndash;--%>
<%--  Created by IntelliJ IDEA.--%>
<%--  User: Avinash Raj--%>
<%--  Date: 31-05-2026--%>
<%--  Time: 15:40--%>
<%--  To change this template use File | Settings | File Templates.--%>
<%--&ndash;%&gt;--%>
<%--<%@ include file="/WEB-INF/views/common/header.jsp" %>--%>

<%--<h2>My Profile</h2>--%>

<%--<form method="post"--%>
<%--      action="${pageContext.request.contextPath}/customer/profile">--%>

<%--  <label>First Name</label>--%>

<%--  <input type="text"--%>
<%--         name="firstName"--%>
<%--         value="${customer.firstName}">--%>

<%--  <br><br>--%>

<%--  <label>Last Name</label>--%>

<%--  <input type="text"--%>
<%--         name="lastName"--%>
<%--         value="${customer.lastName}">--%>

<%--  <br><br>--%>

<%--  <label>Email</label>--%>

<%--  <input type="email"--%>
<%--         name="email"--%>
<%--         value="${customer.email}">--%>

<%--  <br><br>--%>

<%--  <label>Phone</label>--%>

<%--  <input type="text"--%>
<%--         name="phone"--%>
<%--         value="${customer.phone}">--%>

<%--  <br><br>--%>

<%--  <button type="submit">--%>
<%--    Update Profile--%>
<%--  </button>--%>

<%--</form>--%>

<%--<%@ include file="/WEB-INF/views/common/footer.jsp" %>--%>






<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%@ include file="/WEB-INF/views/common/header.jsp" %>
<%@ include file="/WEB-INF/views/common/navbar.jsp" %>

<div class="page-wrapper">

  ```
  <%@ include file="/WEB-INF/views/common/customer-sidebar.jsp" %>

  <div class="main-content">

    <div class="page-header">
      <h1>My Profile</h1>
    </div>

    <div class="welcome-banner">

      <div>

        <h2>Manage Your Profile</h2>

        <p>
          Update your personal information and keep your account details current.
        </p>

      </div>

      <div class="banner-icon">
        👤
      </div>

    </div>

    <div class="card">

      <div class="card-header">
        <h3>Profile Information</h3>
      </div>

      <div class="card-body">

        <form method="post"
              action="${pageContext.request.contextPath}/customer/profile">

          <div class="form-row">

            <div class="form-group">

              <label>First Name</label>

              <input type="text"
                     name="firstName"
                     value="${customer.firstName}"
                     required>

            </div>

            <div class="form-group">

              <label>Last Name</label>

              <input type="text"
                     name="lastName"
                     value="${customer.lastName}"
                     required>

            </div>

          </div>

          <div class="form-row">

            <div class="form-group">

              <label>Email</label>

              <input type="email"
                     name="email"
                     value="${customer.email}"
                     required>

            </div>

            <div class="form-group">

              <label>Phone</label>

              <input type="text"
                     name="phone"
                     value="${customer.phone}"
                     required>

            </div>

          </div>

          <button type="submit"
                  class="btn btn-primary">

            Update Profile

          </button>

        </form>

      </div>

    </div>

  </div>
  ```

</div>

<%@ include file="/WEB-INF/views/common/footer.jsp" %>
