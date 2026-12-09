<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="titulo" value="Inicio" />
<%@ include file="/comun/cabecera.jsp" %>

<div class="page-head">
    <div>
        <h1>Bienvenido, ${sessionScope.usuario.nombres}</h1>
        <p>${sessionScope.usuario.nombreRol} - Sistema Integral de Gestion de Atencion y Mantenimiento de Equipos</p>
    </div>
</div>

<div class="grid grid-3">
    <div class="stat">
        <span>Usuario</span>
        <strong>${sessionScope.usuario.usuario}</strong>
    </div>
    <div class="stat">
        <span>Rol asignado</span>
        <strong>${sessionScope.usuario.nombreRol}</strong>
    </div>
    <div class="stat">
        <span>Sesiones activas</span>
        <strong>${applicationScope.sesionesActivas}</strong>
    </div>
</div>

<div class="bloque">
    <h2>Que puede hacer en el sistema</h2>
    <ul class="muted">
        <li>Registrar clientes y sus equipos, y mantenerlos actualizados.</li>
        <li>Registrar la recepcion de un equipo con su falla, diagnostico inicial y tecnico responsable.</li>
        <li>Consultar los servicios por estado, tecnico, cliente o fechas, y revisar el historial de un equipo.</li>
        <li>Emitir reportes de servicios por estado y de carga de trabajo por tecnico.</li>
    </ul>
</div>

<script src="${pageContext.request.contextPath}/js/validaciones.js"></script>
<%@ include file="/comun/pie.jsp" %>
