<%--&lt;%&ndash;--%>
<%--  Created by IntelliJ IDEA.--%>
<%--  User: Avinash Raj--%>
<%--  Date: 31-05-2026--%>
<%--  Time: 15:32--%>
<%--  To change this template use File | Settings | File Templates.--%>
<%--&ndash;%&gt;--%>
<%--<%@ page contentType="text/html;charset=UTF-8" language="java" %>--%>
<%--<%@ taglib prefix="c"--%>
<%--           uri="jakarta.tags.core" %>--%>

<%--<%@ include file="/WEB-INF/views/common/header.jsp" %>--%>
<%--<%@ include file="/WEB-INF/views/common/navbar.jsp" %>--%>
<%--<%@ include file="/WEB-INF/views/common/admin-sidebar.jsp" %>--%>

<%--<h2>User Management</h2>--%>

<%--<table border="1">--%>

<%--  <tr>--%>

<%--    <th>ID</th>--%>
<%--    <th>Username</th>--%>
<%--    <th>Role</th>--%>

<%--  </tr>--%>

<%--  <c:forEach var="user"--%>
<%--             items="${users}">--%>

<%--    <tr>--%>

<%--      <td>${user.userId}</td>--%>

<%--      <td>${user.username}</td>--%>

<%--      <td>${user.role}</td>--%>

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
      <h1>User Management</h1>
    </div>

    <div class="card">

      <div class="card-header">
        <h3>Registered Users</h3>
      </div>

      <div class="card-body">

        <c:if test="${not empty users}">

          <div class="table-wrapper">

            <table>

              <thead>

              <tr>

                <th>ID</th>
                <th>Username</th>
                <th>Role</th>

              </tr>

              </thead>

              <tbody>

              <c:forEach var="user"
                         items="${users}">

                <tr>

                  <td>
                      ${user.userId}
                  </td>

                  <td>
                      ${user.username}
                  </td>

                  <td>

                    <c:choose>

                      <c:when test="${user.role == 'ADMIN'}">

                                            <span class="badge badge-danger">
                                                ${user.role}
                                            </span>

                      </c:when>

                      <c:when test="${user.role == 'RECEPTIONIST'}">

                                            <span class="badge badge-warning">
                                                ${user.role}
                                            </span>

                      </c:when>

                      <c:otherwise>

                                            <span class="badge badge-success">
                                                ${user.role}
                                            </span>

                      </c:otherwise>

                    </c:choose>

                  </td>

                </tr>

              </c:forEach>

              </tbody>

            </table>

          </div>

        </c:if>

        <c:if test="${empty users}">

          <p>
            No users found.
          </p>

        </c:if>

      </div>

    </div>

  </div>
  ```

</div>

<%@ include file="/WEB-INF/views/common/footer.jsp" %>

