<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="titulo" value="Carga por tecnico" />
<%@ include file="/comun/cabecera.jsp" %>
<%@ include file="/comun/mensajes.jsp" %>

<div class="page-head">
    <div>
        <h1>Carga de trabajo por tecnico</h1>
        <p>CU07 - Servicios asignados a cada tecnico, agrupados por estado.</p>
    </div>
    <c:if test="${sessionScope.usuario.nombreRol == 'Administrador'}">
        <a class="btn btn-secondary" href="${pageContext.request.contextPath}/reporte?type=porEstado">Reporte por estado</a>
    </c:if>
</div>

<div class="card">
    <form action="${pageContext.request.contextPath}/reporte" method="get">
        <input type="hidden" name="type" value="porTecnico">
        <div class="filter-grid">
            <div class="form-group">
                <label for="desde">Desde</label>
                <input id="desde" class="form-control" type="date" name="desde" value="${desde}">
            </div>
            <div class="form-group">
                <label for="hasta">Hasta</label>
                <input id="hasta" class="form-control" type="date" name="hasta" value="${hasta}">
            </div>
            <c:if test="${sessionScope.usuario.nombreRol == 'Administrador'}">
                <div class="form-group">
                    <label for="idTecnico">Tecnico</label>
                    <select id="idTecnico" class="form-control" name="idTecnico">
                        <option value="">Todos</option>
                        <c:forEach var="tec" items="${tecnicos}">
                            <option value="${tec.idUsuario}" ${filtroTecnico == tec.idUsuario ? 'selected' : ''}>
                                ${tec.nombreCompleto}
                            </option>
                        </c:forEach>
                    </select>
                </div>
            </c:if>
            <div class="form-group">
                <button type="submit" class="btn btn-primary btn-block">Generar reporte</button>
            </div>
        </div>
    </form>
</div>

<c:set var="granTotal" value="0" />
<div class="card">
    <div class="card-header">
        <h2>Carga por tecnico</h2>
        <span class="muted">${carga.size()} tecnico(s)</span>
    </div>
    <div class="table-wrap">
        <table>
            <thead>
            <tr>
                <th>Tecnico</th>
                <th class="num">Recibido</th>
                <th class="num">En diagnostico</th>
                <th class="num">En reparacion</th>
                <th class="num">Listo para entrega</th>
                <th class="num">Entregado</th>
                <th class="num">Total</th>
            </tr>
            </thead>
            <tbody>
            <c:forEach var="c" items="${carga}">
                <c:set var="granTotal" value="${granTotal + c.total}" />
                <tr>
                    <td>${c.nombreTecnico}</td>
                    <td class="num">${c.recibido}</td>
                    <td class="num">${c.enDiagnostico}</td>
                    <td class="num">${c.enReparacion}</td>
                    <td class="num">${c.listoEntrega}</td>
                    <td class="num">${c.entregado}</td>
                    <td class="num"><strong>${c.total}</strong></td>
                </tr>
            </c:forEach>
            <c:if test="${empty carga}">
                <tr><td colspan="7" class="empty">No hay tecnicos activos para mostrar.</td></tr>
            </c:if>
            <c:if test="${not empty carga}">
                <tr>
                    <th>Total general</th>
                    <th class="num" colspan="6">${granTotal}</th>
                </tr>
            </c:if>
            </tbody>
        </table>
    </div>
</div>

<%@ include file="/comun/pie.jsp" %>
