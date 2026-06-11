<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ include file="/WEB-INF/views/common/header.jsp" %>
<%@ include file="/WEB-INF/views/common/navbar.jsp" %>

<div class="page-wrapper">
<%@ include file="/WEB-INF/views/common/customer-sidebar.jsp" %>
<div class="main-content">

    <%@ include file="/WEB-INF/views/common/messages.jsp" %>

    <div class="welcome-banner">
        <div>
            <h2>Welcome, ${sessionScope.username} </h2>
            <p>Manage your bookings and explore our rooms.</p>
        </div>
        <div class="banner-icon"></div>
    </div>

    <div class="page-header">
        <div>
            <h1>Customer Dashboard</h1>
            <div class="breadcrumb">Your booking overview</div>
        </div>
    </div>

    <div class="card">
        <div class="card-header">
            <h3>Quick Actions</h3>
        </div>
        <div class="card-body" style="display:flex;gap:1rem;flex-wrap:wrap;">
            <a href="${pageContext.request.contextPath}/customer/booking" class="btn btn-primary"> Book a Room</a>
            <a href="${pageContext.request.contextPath}/customer/my-bookings" class="btn btn-secondary"> My Bookings</a>
            <a href="${pageContext.request.contextPath}/customer/profile" class="btn btn-outline"> My Profile</a>
        </div>
    </div>

</div>
</div>
<%@ include file="/WEB-INF/views/common/footer.jsp" %>
