<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>LAPZENT - ${titulo}</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilos.css">
</head>
<body>
<header class="topbar">
    <div class="topbar-inner">
        <a class="brand" href="${pageContext.request.contextPath}/principal.jsp">LAP<span>ZENT</span></a>

        <nav class="menu">
            <a href="${pageContext.request.contextPath}/principal.jsp">Inicio</a>

            <c:if test="${sessionScope.usuario.nombreRol == 'Administrador' or sessionScope.usuario.nombreRol == 'Recepcionista'}">
                <a href="${pageContext.request.contextPath}/cliente?type=list">Clientes</a>
                <a href="${pageContext.request.contextPath}/equipo?type=list">Equipos</a>
            </c:if>

            <c:if test="${sessionScope.usuario.nombreRol == 'Administrador'}">
                <a href="${pageContext.request.contextPath}/usuario?type=list">Usuarios</a>
            </c:if>

            <a href="${pageContext.request.contextPath}/consulta?type=consulta">Servicios</a>

            <c:if test="${sessionScope.usuario.nombreRol == 'Administrador' or sessionScope.usuario.nombreRol == 'Recepcionista'}">
                <a href="${pageContext.request.contextPath}/servicio">Nuevo servicio</a>
            </c:if>

            <a href="${pageContext.request.contextPath}/consulta?type=historial">Historial</a>

            <c:if test="${sessionScope.usuario.nombreRol == 'Administrador'}">
                <a href="${pageContext.request.contextPath}/reporte?type=porEstado">Reportes</a>
            </c:if>
            <c:if test="${sessionScope.usuario.nombreRol == 'Tecnico'}">
                <a href="${pageContext.request.contextPath}/reporte?type=porTecnico">Mi carga</a>
            </c:if>
        </nav>

        <div class="userbox">
            <div class="userdata">
                <span class="user-name">${sessionScope.usuario.nombreCompleto}</span>
                <span class="user-role">${sessionScope.usuario.nombreRol}</span>
            </div>
            <a class="btn btn-outline btn-sm" href="${pageContext.request.contextPath}/logout">Salir</a>
        </div>
    </div>
</header>
<main class="container">
