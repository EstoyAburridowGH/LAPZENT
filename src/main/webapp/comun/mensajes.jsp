<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:if test="${not empty sessionScope.msg}">
    <div class="alert alert-success">${sessionScope.msg}</div>
    <c:remove var="msg" scope="session" />
</c:if>
<c:if test="${not empty requestScope.error}">
    <div class="alert alert-danger">${requestScope.error}</div>
</c:if>
