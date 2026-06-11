<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ include file="/WEB-INF/views/common/header.jsp" %>
<%@ include file="/WEB-INF/views/common/navbar.jsp" %>

<div class="auth-page">
    <div class="auth-card">

        <div class="auth-logo">
            <div class="logo-icon"></div>
            <h2>Welcome Back</h2>
            <p class="auth-subtitle">Sign in to Hotel Management System</p>
        </div>

        <%@ include file="/WEB-INF/views/common/messages.jsp" %>

        <form method="post" action="${pageContext.request.contextPath}/login">

            <div class="form-group">
                <label> Username</label>
                <input type="text" name="username" placeholder="Enter your username" required autofocus>
            </div>

            <div class="form-group">
                <label> Password</label>
                <input type="password" name="password" placeholder="Enter your password" required>
            </div>

            <button type="submit" class="btn btn-primary btn-full">Sign In →</button>

        </form>

        <div class="auth-link">
            Don't have an account? <a href="${pageContext.request.contextPath}/register">Register Here</a>
        </div>

    </div>
</div>

<%@ include file="/WEB-INF/views/common/footer.jsp" %>
