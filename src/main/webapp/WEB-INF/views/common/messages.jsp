<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:if test="${not empty successMessage}">
    <div class="alert alert-success"> ${successMessage}</div>
</c:if>
<c:if test="${not empty errorMessage}">
    <div class="alert alert-error"> ${errorMessage}</div>
</c:if>
<c:if test="${not empty warningMessage}">
    <div class="alert alert-warning"> ${warningMessage}</div>
</c:if>
