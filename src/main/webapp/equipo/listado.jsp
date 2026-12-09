<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="titulo" value="Equipos" />
<%@ include file="/comun/cabecera.jsp" %>
<%@ include file="/comun/mensajes.jsp" %>

<div class="page-head">
    <div>
        <h1>Equipos</h1>
        <p>CU02 - Registro y mantenimiento de los equipos de cada cliente.</p>
    </div>
    <a class="btn btn-primary" href="${pageContext.request.contextPath}/equipo?type=nuevo">Nuevo equipo</a>
</div>

    <div class="table-wrap">
        <table>
            <thead>
            <tr>
                <th>Equipo</th>
                <th>Cliente</th>
                <th>Serie</th>
                <th>Estado</th>
                <th>Acciones</th>
            </tr>
            </thead>
            <tbody>
            <c:forEach var="equipo" items="${equipos}">
                <tr>
                    <td>${equipo.descripcion}</td>
                    <td>${equipo.nombreCliente}<br><span class="muted">${equipo.documentoCliente}</span></td>
                    <td>${equipo.serie}</td>
                    <td>
                        <span class="badge ${equipo.estado == 'A' ? 'badge-activo' : 'badge-inactivo'}">
                            ${equipo.estado == 'A' ? 'Activo' : 'Inactivo'}
                        </span>
                    </td>
                    <td class="actions">
                        <a class="btn btn-secondary btn-sm"
                           href="${pageContext.request.contextPath}/equipo?type=editar&id=${equipo.idEquipo}">Editar</a>
                        <a class="btn btn-danger btn-sm"
                           href="${pageContext.request.contextPath}/equipo?type=eliminar&id=${equipo.idEquipo}"
                           data-confirm="Dar de baja el equipo ${equipo.descripcion}?">Dar de baja</a>
                    </td>
                </tr>
            </c:forEach>
            <c:if test="${empty equipos}">
                <tr><td colspan="5" class="empty">No hay equipos registrados.</td></tr>
            </c:if>
            </tbody>
        </table>
    </div>

<script src="${pageContext.request.contextPath}/js/validaciones.js"></script>
<%@ include file="/comun/pie.jsp" %>
