<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ include file="/WEB-INF/views/common/header.jsp" %>
<%@ include file="/WEB-INF/views/common/navbar.jsp" %>

<div class="page-wrapper">
<%@ include file="/WEB-INF/views/common/receptionist-sidebar.jsp" %>
<div class="main-content">

    <%@ include file="/WEB-INF/views/common/messages.jsp" %>

    <div class="welcome-banner">
        <div>
            <h2>Welcome, ${sessionScope.username}! </h2>
            <p>Manage check-ins, check-outs and walk-in bookings.</p>
        </div>
        <div class="banner-icon"></div>
    </div>

    <div class="page-header">
        <div>
            <h1>Receptionist Dashboard</h1>
            <div class="breadcrumb">Front desk operations</div>
        </div>
    </div>

    <div class="card">
        <div class="card-header">
            <h3>Quick Actions</h3>
        </div>
        <div class="card-body" style="display:flex;gap:1rem;flex-wrap:wrap;">
            <a href="${pageContext.request.contextPath}/receptionist/check-in" class="btn btn-primary"> Check In</a>
            <a href="${pageContext.request.contextPath}/receptionist/check-out" class="btn btn-secondary"> Check Out</a>
            <a href="${pageContext.request.contextPath}/receptionist/walk-in" class="btn btn-outline"> Walk-in Booking</a>
            <a href="${pageContext.request.contextPath}/receptionist/guests" class="btn btn-warning"> View Guests</a>
        </div>
    </div>

</div>
</div>
<%@ include file="/WEB-INF/views/common/footer.jsp" %>
