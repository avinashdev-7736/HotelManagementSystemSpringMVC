<%--&lt;%&ndash;--%>
<%--  Admin Payment Management page--%>
<%--&ndash;%&gt;--%>
<%--<%@ page contentType="text/html;charset=UTF-8" language="java" %>--%>
<%--<%@ taglib prefix="c"--%>
<%--           uri="jakarta.tags.core" %>--%>
<%--<%@ taglib prefix="fmt"--%>
<%--           uri="jakarta.tags.fmt" %>--%>

<%--<%@ include file="/WEB-INF/views/common/header.jsp" %>--%>
<%--<%@ include file="/WEB-INF/views/common/admin-sidebar.jsp" %>--%>

<%--<h2>Payment Management</h2>--%>

<%--<c:if test="${not empty payments}">--%>

<%--  <table border="1" style="width: 100%; border-collapse: collapse;">--%>

<%--    <tr style="background-color: #f2f2f2;">--%>

<%--      <th style="padding: 10px;">Payment ID</th>--%>
<%--      <th style="padding: 10px;">Booking ID</th>--%>
<%--      <th style="padding: 10px;">Customer</th>--%>
<%--      <th style="padding: 10px;">Amount</th>--%>
<%--      <th style="padding: 10px;">Payment Date</th>--%>
<%--      <th style="padding: 10px;">Status</th>--%>

<%--    </tr>--%>

<%--    <c:forEach var="payment"--%>
<%--               items="${payments}">--%>

<%--      <tr style="border-bottom: 1px solid #ddd;">--%>

<%--        <td style="padding: 10px;">--%>
<%--          ${payment.paymentId}--%>
<%--        </td>--%>

<%--        <td style="padding: 10px;">--%>
<%--          ${payment.booking.bookingId}--%>
<%--        </td>--%>

<%--        <td style="padding: 10px;">--%>
<%--          ${payment.booking.customer.firstName}--%>
<%--          ${payment.booking.customer.lastName}--%>
<%--        </td>--%>

<%--        <td style="padding: 10px;">--%>
<%--          <fmt:formatNumber value="${payment.amount}"--%>
<%--                            type="currency"--%>
<%--                            currencySymbol="$"/>--%>
<%--        </td>--%>

<%--        <td style="padding: 10px;">--%>
<%--          ${payment.paymentDate}--%>
<%--        </td>--%>

<%--        <td style="padding: 10px;">--%>
<%--          <c:choose>--%>
<%--            <c:when test="${payment.paymentStatus == 'PAID'}">--%>
<%--              <span style="color: green; font-weight: bold;">--%>
<%--                ${payment.paymentStatus}--%>
<%--              </span>--%>
<%--            </c:when>--%>
<%--            <c:when test="${payment.paymentStatus == 'FAILED'}">--%>
<%--              <span style="color: red; font-weight: bold;">--%>
<%--                ${payment.paymentStatus}--%>
<%--              </span>--%>
<%--            </c:when>--%>
<%--            <c:otherwise>--%>
<%--              <span style="color: orange; font-weight: bold;">--%>
<%--                ${payment.paymentStatus}--%>
<%--              </span>--%>
<%--            </c:otherwise>--%>
<%--          </c:choose>--%>
<%--        </td>--%>

<%--      </tr>--%>

<%--    </c:forEach>--%>

<%--  </table>--%>

<%--</c:if>--%>

<%--<c:if test="${empty payments}">--%>
<%--  <p style="margin-top: 20px; color: #666;">--%>
<%--    No payments found.--%>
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
  <%@ include file="/WEB-INF/views/common/admin-sidebar.jsp" %>

  <div class="main-content">

    <div class="page-header">
      <h1>Payment Management</h1>
    </div>

    <div class="card">

      <div class="card-header">
        <h3>Payment Records</h3>
      </div>

      <div class="card-body">

        <c:if test="${not empty payments}">

          <div class="table-wrapper">

            <table>

              <thead>

              <tr>

                <th>Payment ID</th>
                <th>Booking ID</th>
                <th>Customer</th>
                <th>Amount</th>
                <th>Payment Date</th>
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
                      ${payment.booking.customer.firstName}
                      ${payment.booking.customer.lastName}
                  </td>

                  <td>
                    <fmt:formatNumber
                            value="${payment.amount}"
                            type="currency"
                            currencySymbol="$"/>
                  </td>

                  <td>
                      ${payment.paymentDate}
                  </td>

                  <td>

                    <c:choose>

                      <c:when test="${payment.paymentStatus == 'PAID'}">

                                            <span class="badge badge-success">
                                                ${payment.paymentStatus}
                                            </span>

                      </c:when>

                      <c:when test="${payment.paymentStatus == 'FAILED'}">

                                            <span class="badge badge-danger">
                                                ${payment.paymentStatus}
                                            </span>

                      </c:when>

                      <c:otherwise>

                                            <span class="badge badge-warning">
                                                ${payment.paymentStatus}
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

        <c:if test="${empty payments}">

          <p>
            No payments found.
          </p>

        </c:if>

      </div>

    </div>

  </div>
  ```

</div>

<%@ include file="/WEB-INF/views/common/footer.jsp" %>

