<%--
  Created by IntelliJ IDEA.
  User: Avinash Raj
  Date: 10-06-2026
  Time: 20:36
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%@ taglib prefix="c"
           uri="jakarta.tags.core" %>

<%@ taglib prefix="fmt"
           uri="jakarta.tags.fmt" %>

<%@ include file="/WEB-INF/views/common/header.jsp" %>

<div class="page-wrapper">

    <%@ include file="/WEB-INF/views/common/customer-sidebar.jsp" %>

    <div class="main-content">

        <div class="page-header">
            <h1>My Payments</h1>
        </div>

        <c:if test="${empty payments}">
            <div class="card">
                <div class="card-body">
                    <p>
                        No payment records found.
                    </p>

                    <a href="${pageContext.request.contextPath}/customer/booking"
                       class="btn btn-primary">
                        Book a Room
                    </a>
                </div>
            </div>
        </c:if>

        <c:if test="${not empty payments}">

            <div class="table-wrapper">

                <table>

                    <thead>
                    <tr>
                        <th>Payment ID</th>
                        <th>Booking ID</th>
                        <th>Room Number</th>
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
                                    ${payment.booking.room.roomNumber}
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
                                            PAID
                                        </span>
                                    </c:when>

                                    <c:when test="${payment.paymentStatus == 'FAILED'}">
                                        <span class="badge badge-danger">
                                            FAILED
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

    </div>

</div>

<%@ include file="/WEB-INF/views/common/footer.jsp" %>
