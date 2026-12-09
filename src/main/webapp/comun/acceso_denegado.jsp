<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="titulo" value="Acceso denegado" />
<%@ include file="/comun/cabecera.jsp" %>

<div class="card">
    <div class="card-header"><h2>Acceso denegado</h2></div>
    <div class="alert alert-danger">
        Su rol (${sessionScope.usuario.nombreRol}) no tiene permiso para entrar a esta opcion.
    </div>
    <a class="btn btn-primary" href="${pageContext.request.contextPath}/principal.jsp">Volver al inicio</a>
</div>

<%@ include file="/comun/pie.jsp" %>
