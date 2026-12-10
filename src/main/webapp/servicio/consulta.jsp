<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib prefix="lz" uri="http://lapzent.cibertec/tags" %>
<c:set var="titulo" value="Consultar servicios" />
<%@ include file="/comun/cabecera.jsp" %>
<%@ include file="/comun/mensajes.jsp" %>

<div class="page-head">
    <div>
        <h1>Consultar servicios</h1>
        <p>CU04 - Filtre por estado, tecnico, cliente o rango de fechas.</p>
    </div>
    <c:if test="${sessionScope.usuario.nombreRol != 'Tecnico'}">
        <a class="btn btn-primary" href="${pageContext.request.contextPath}/servicio">Nuevo servicio</a>
    </c:if>
</div>

<div class="card">
    <form action="${pageContext.request.contextPath}/consulta" method="get" data-validar>
        <input type="hidden" name="type" value="consulta">
        <div class="filter-grid">
            <div class="form-group">
                <label for="idEstado">Estado</label>
                <select id="idEstado" class="form-control" name="idEstado">
                    <option value="">Todos</option>
                    <c:forEach var="estado" items="${estados}">
                        <option value="${estado.idEstado}" ${filtroEstado == estado.idEstado ? 'selected' : ''}>
                            ${estado.nombre}
                        </option>
                    </c:forEach>
                </select>
            </div>

            <c:if test="${sessionScope.usuario.nombreRol != 'Tecnico'}">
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
                <label for="idCliente">Cliente</label>
                <select id="idCliente" class="form-control" name="idCliente">
                    <option value="">Todos</option>
                    <c:forEach var="cli" items="${clientes}">
                        <option value="${cli.idCliente}" ${filtroCliente == cli.idCliente ? 'selected' : ''}>
                            ${cli.nombreCompleto}
                        </option>
                    </c:forEach>
                </select>
            </div>

            <div class="form-group">
                <label for="desde">Desde</label>
                <input id="desde" class="form-control" type="date" name="desde" value="${filtroDesde}">
            </div>

            <div class="form-group">
                <label for="hasta">Hasta</label>
                <input id="hasta" class="form-control" type="date" name="hasta" value="${filtroHasta}">
            </div>

            <div class="form-group">
                <button type="submit" class="btn btn-primary btn-block">Buscar</button>
            </div>
        </div>
        <c:if test="${sessionScope.usuario.nombreRol == 'Tecnico'}">
            <p class="muted">Como tecnico solo se muestran los servicios asignados a usted.</p>
        </c:if>
    </form>
</div>

<div class="card">
    <div class="card-header">
        <h2>Resultados</h2>
        <span class="muted">${servicios.size()} servicio(s)</span>
    </div>
    <div class="table-wrap">
        <table>
            <thead>
            <tr>
                <th>N°</th>
                <th>Fecha de ingreso</th>
                <th>Cliente</th>
                <th>Equipo</th>
                <th>Tecnico</th>
                <th>Estado</th>
                <th>Acciones</th>
            </tr>
            </thead>
            <tbody>
            <c:forEach var="s" items="${servicios}">
                <tr>
                    <td>${s.idServicio}</td>
                    <td><fmt:formatDate value="${s.fechaIngreso}" pattern="dd/MM/yyyy HH:mm" /></td>
                    <td>${s.nombreCliente}</td>
                    <td>${s.equipoDescripcion}<c:if test="${not empty s.serie}"> - ${s.serie}</c:if></td>
                    <td>${s.nombreTecnico}</td>
                    <td><lz:estado valor="${s.nombreEstado}" /></td>
                    <td>
                        <a class="btn btn-secondary btn-sm"
                           href="${pageContext.request.contextPath}/consulta?type=detalle&id=${s.idServicio}">Ver detalle</a>
                    </td>
                </tr>
            </c:forEach>
            <c:if test="${empty servicios}">
                <tr><td colspan="7" class="empty">No se encontraron servicios con los filtros indicados.</td></tr>
            </c:if>
            </tbody>
        </table>
    </div>
</div>

<script src="${pageContext.request.contextPath}/js/validaciones.js"></script>
<%@ include file="/comun/pie.jsp" %>
