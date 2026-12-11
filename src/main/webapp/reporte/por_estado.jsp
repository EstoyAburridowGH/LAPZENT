<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib prefix="lz" uri="http://lapzent.cibertec/tags" %>
<c:set var="titulo" value="Reporte por estado" />
<%@ include file="/comun/cabecera.jsp" %>
<%@ include file="/comun/mensajes.jsp" %>

<div class="page-head">
    <div>
        <h1>Servicios por estado y periodo</h1>
        <p>CU06 - Cantidad y detalle de servicios por estado de atencion.</p>
    </div>
    <a class="btn btn-secondary" href="${pageContext.request.contextPath}/reporte?type=porTecnico">Carga por tecnico</a>
</div>

<div class="card">
    <form action="${pageContext.request.contextPath}/reporte" method="get">
        <input type="hidden" name="type" value="porEstado">
        <div class="filter-grid">
            <div class="form-group">
                <label for="desde">Desde</label>
                <input id="desde" class="form-control" type="date" name="desde" value="${desde}">
            </div>
            <div class="form-group">
                <label for="hasta">Hasta</label>
                <input id="hasta" class="form-control" type="date" name="hasta" value="${hasta}">
            </div>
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
            <div class="form-group">
                <button type="submit" class="btn btn-primary btn-block">Generar reporte</button>
            </div>
        </div>
    </form>
</div>

<c:set var="total" value="0" />
<div class="card">
    <div class="card-header"><h2>Totales por estado</h2></div>
    <div class="table-wrap">
        <table>
            <thead>
            <tr><th>Estado</th><th class="num">Cantidad</th></tr>
            </thead>
            <tbody>
            <c:forEach var="r" items="${resumen}">
                <c:set var="total" value="${total + r.cantidad}" />
                <tr>
                    <td>${r.nombreEstado}</td>
                    <td class="num">${r.cantidad}</td>
                </tr>
            </c:forEach>
            <c:if test="${empty resumen}">
                <tr><td colspan="2" class="empty">No hay servicios en el periodo indicado.</td></tr>
            </c:if>
            <c:if test="${not empty resumen}">
                <tr>
                    <th>Total</th>
                    <th class="num">${total}</th>
                </tr>
            </c:if>
            </tbody>
        </table>
    </div>
</div>

<div class="card">
    <div class="card-header">
        <h2>Detalle de servicios</h2>
        <span class="muted">${detalle.size()} servicio(s)</span>
    </div>
    <div class="table-wrap">
        <table>
            <thead>
            <tr>
                <th>N°</th>
                <th>Fecha</th>
                <th>Cliente</th>
                <th>Equipo</th>
                <th>Tecnico</th>
                <th>Estado</th>
            </tr>
            </thead>
            <tbody>
            <c:forEach var="s" items="${detalle}">
                <tr>
                    <td>${s.idServicio}</td>
                    <td><fmt:formatDate value="${s.fechaIngreso}" pattern="dd/MM/yyyy" /></td>
                    <td>${s.nombreCliente}</td>
                    <td>${s.equipoDescripcion}</td>
                    <td>${s.nombreTecnico}</td>
                    <td><lz:estado valor="${s.nombreEstado}" /></td>
                </tr>
            </c:forEach>
            <c:if test="${empty detalle}">
                <tr><td colspan="6" class="empty">Sin servicios para mostrar.</td></tr>
            </c:if>
            </tbody>
        </table>
    </div>
</div>

<%@ include file="/comun/pie.jsp" %>
