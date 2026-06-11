<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ include file="/WEB-INF/views/common/header.jsp" %>
<%@ include file="/WEB-INF/views/common/navbar.jsp" %>
<div style="display:flex;flex-direction:column;align-items:center;justify-content:center;min-height:60vh;text-align:center;padding:2rem;">
    <div style="font-size:5rem;margin-bottom:1rem;"></div>
    <h1 style="font-size:4rem;font-weight:800;color:#1A2C5B;margin-bottom:0.5rem;">403</h1>
    <h2 style="color:#64748B;margin-bottom:1rem;">Access Denied</h2>
    <p style="color:#64748B;margin-bottom:2rem;">You don't have permission to access this page.</p>
    <a href="${pageContext.request.contextPath}/login" class="btn btn-primary">← Back to Login</a>
</div>
<%@ include file="/WEB-INF/views/common/footer.jsp" %>
