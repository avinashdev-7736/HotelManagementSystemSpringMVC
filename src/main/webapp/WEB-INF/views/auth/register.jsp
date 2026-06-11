<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ include file="/WEB-INF/views/common/header.jsp" %>
<%@ include file="/WEB-INF/views/common/navbar.jsp" %>

<div class="auth-page">
    <div class="auth-card" style="max-width:520px;">

        <div class="auth-logo">
            <div class="logo-icon"></div>
            <h2>Create Account</h2>
            <p class="auth-subtitle">Register as a new customer</p>
        </div>

        <%@ include file="/WEB-INF/views/common/messages.jsp" %>

        <form method="post" action="${pageContext.request.contextPath}/register">

            <div class="divider">Account Details</div>

            <div class="form-row">
                <div class="form-group">
                    <label> Username</label>
                    <input type="text" name="username" placeholder="Choose username" required pattern="[A-Za-z0-9_]+">
                </div>
                <div class="form-group">
                    <label> Password</label>
                    <input type="password" name="password" placeholder="Choose password" required>
                </div>
            </div>

            <div class="divider">Personal Details</div>

            <div class="form-row">
                <div class="form-group">
                    <label>First Name</label>
                    <input type="text" name="firstName" placeholder="First name" required pattern="[A-Za-z ]+">
                </div>
                <div class="form-group">
                    <label>Last Name</label>
                    <input type="text" name="lastName" placeholder="Last name" required pattern="[A-Za-z ]+">
                </div>
            </div>

            <div class="form-group">
                <label> Email</label>
                <input type="email" name="email" placeholder="your@email.com" required>
            </div>

            <div class="form-group">
                <label> Phone</label>
                <input type="text" name="phone" placeholder="+91 9876543210" required pattern="[6-9][0-9]{9}">
            </div>

            <button type="submit" class="btn btn-primary btn-full">Create Account →</button>

        </form>

        <div class="auth-link">
            Already have an account? <a href="${pageContext.request.contextPath}/login">Login Here</a>
        </div>

    </div>
</div>

<%@ include file="/WEB-INF/views/common/footer.jsp" %>
