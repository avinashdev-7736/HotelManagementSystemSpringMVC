<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ include file="/WEB-INF/views/common/header.jsp" %>
<%@ include file="/WEB-INF/views/common/navbar.jsp" %>

<div class="page-wrapper">
<%@ include file="/WEB-INF/views/common/admin-sidebar.jsp" %>
<div class="main-content">

    <%@ include file="/WEB-INF/views/common/messages.jsp" %>

    <div class="welcome-banner">
        <div>
            <h2>Welcome back, ${sessionScope.username}! </h2>
            <p>Here's what's happening in your hotel today.</p>
        </div>
        <div class="banner-icon"></div>
    </div>

    <div class="page-header">
        <div>
            <h1>Admin Dashboard</h1>
            <div class="breadcrumb">Overview of hotel operations</div>
        </div>
    </div>

    <div class="stats-grid">
        <div class="stat-card">
            <div class="stat-icon teal"></div>
            <div class="stat-info">
                <div class="stat-value">${dashboard.totalRooms}</div>
                <div class="stat-label">Total Rooms</div>
            </div>
        </div>
        <div class="stat-card">
            <div class="stat-icon green"></div>
            <div class="stat-info">
                <div class="stat-value">${dashboard.availableRooms}</div>
                <div class="stat-label">Available Rooms</div>
            </div>
        </div>
        <div class="stat-card">
            <div class="stat-icon red"></div>
            <div class="stat-info">
                <div class="stat-value">${dashboard.occupiedRooms}</div>
                <div class="stat-label">Occupied Rooms</div>
            </div>
        </div>
        <div class="stat-card">
            <div class="stat-icon navy"></div>
            <div class="stat-info">
                <div class="stat-value">${dashboard.totalBookings}</div>
                <div class="stat-label">Total Bookings</div>
            </div>
        </div>
        <div class="stat-card">
            <div class="stat-icon amber"></div>
            <div class="stat-info">
                <div class="stat-value">₹${dashboard.totalPayments}</div>
                <div class="stat-label">Total Revenue</div>
            </div>
        </div>
    </div>

    <div class="card">
        <div class="card-header">
            <h3>Quick Actions</h3>
        </div>
        <div class="card-body" style="display:flex;gap:1rem;flex-wrap:wrap;">
            <a href="${pageContext.request.contextPath}/admin/rooms" class="btn btn-primary">🛏 Manage Rooms</a>
            <a href="${pageContext.request.contextPath}/admin/bookings" class="btn btn-secondary"> View Bookings</a>
            <a href="${pageContext.request.contextPath}/admin/users" class="btn btn-outline"> Manage Users</a>
            <a href="${pageContext.request.contextPath}/admin/reports" class="btn btn-warning"> View Reports</a>
        </div>
    </div>

</div>
</div>
<%@ include file="/WEB-INF/views/common/footer.jsp" %>
