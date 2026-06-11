<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<nav class="navbar">
    <div class="logo"> <span>HMS</span></div>
    <div class="menu">
        <c:choose>
            <c:when test="${not empty sessionScope.loggedInUser}">
                <a href="${pageContext.request.contextPath}/">Home</a>
                <c:if test="${sessionScope.role == 'ADMIN'}">
                    <a href="${pageContext.request.contextPath}/admin/dashboard">Dashboard</a>
                </c:if>
                <c:if test="${sessionScope.role == 'CUSTOMER'}">
                    <a href="${pageContext.request.contextPath}/customer/dashboard">Dashboard</a>
                </c:if>
                <c:if test="${sessionScope.role == 'RECEPTIONIST'}">
                    <a href="${pageContext.request.contextPath}/receptionist/dashboard">Dashboard</a>
                </c:if>
                <span style="color:#CBD5E1;font-size:0.88rem;padding:0 0.5rem;"> ${sessionScope.username}</span>
                <a href="${pageContext.request.contextPath}/logout" class="btn-logout">Logout</a>
            </c:when>
            <c:otherwise>
                <a href="${pageContext.request.contextPath}/">Home</a>
                <a href="${pageContext.request.contextPath}/login">Login</a>
                <a href="${pageContext.request.contextPath}/register">Register</a>
            </c:otherwise>
        </c:choose>
    </div>
</nav>
