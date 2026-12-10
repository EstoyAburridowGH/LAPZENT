<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib prefix="lz" uri="http://lapzent.cibertec/tags" %>
<c:set var="titulo" value="Historial del equipo" />
<%@ include file="/comun/cabecera.jsp" %>
<%@ include file="/comun/mensajes.jsp" %>

<div class="page-head">
    <div>
        <h1>Historial del equipo</h1>
        <p>CU05 - Servicios, diagnosticos y acciones registrados para un equipo.</p>
    </div>
</div>

<div class="card">
    <form action="${pageContext.request.contextPath}/consulta" method="get">
        <input type="hidden" name="type" value="historial">
        <div class="filter-grid">
            <div class="form-group" style="grid-column: 1 / -1;">
                <label for="idEquipo">Equipo</label>
                <select id="idEquipo" class="form-control" name="idEquipo" required>
                    <option value="">Seleccione un equipo</option>
                    <c:forEach var="e" items="${equipos}">
                        <option value="${e.idEquipo}" ${param.idEquipo == e.idEquipo ? 'selected' : ''}>
                            ${e.descripcion}<c:if test="${not empty e.serie}"> - ${e.serie}</c:if> - ${e.nombreCliente}
                        </option>
                    </c:forEach>
                </select>
            </div>
            <div class="form-group">
                <button type="submit" class="btn btn-primary">Ver historial</button>
            </div>
        </div>
    </form>
</div>

<c:if test="${not empty equipo}">
    <div class="card">
        <div class="card-header"><h2>Datos del equipo</h2></div>
        <dl class="detail-grid">
            <div>
                <dt>Equipo</dt>
                <dd>${equipo.descripcion}</dd>
            </div>
            <div>
                <dt>Serie</dt>
                <dd>${equipo.serie}</dd>
            </div>
            <div>
                <dt>Cliente</dt>
                <dd>${equipo.nombreCliente} (${equipo.documentoCliente})</dd>
            </div>
            <div>
                <dt>Estado del registro</dt>
                <dd>${equipo.estado == 'A' ? 'Activo' : 'Inactivo'}</dd>
            </div>
        </dl>
    </div>

    <div class="card">
        <div class="card-header">
            <h2>Servicios del equipo</h2>
            <span class="muted">${servicios.size()} registro(s), en orden cronologico</span>
        </div>
        <div class="table-wrap">
            <table>
                <thead>
                <tr>
                    <th>N°</th>
                    <th>Fecha</th>
                    <th>Falla reportada</th>
                    <th>Diagnostico</th>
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
                        <td>${s.fallaReportada}</td>
                        <td>
                            ${s.descripcionDiagnostico}
                            <c:if test="${not empty s.accionRealizada}">
                                <br><span class="muted">Accion: ${s.accionRealizada}</span>
                            </c:if>
                        </td>
                        <td>${s.nombreTecnico}</td>
                        <td><lz:estado valor="${s.nombreEstado}" /></td>
                        <td>
                            <a class="btn btn-secondary btn-sm"
                               href="${pageContext.request.contextPath}/consulta?type=detalle&id=${s.idServicio}">Ver</a>
                        </td>
                    </tr>
                </c:forEach>
                <c:if test="${empty servicios}">
                    <tr><td colspan="7" class="empty">Es el primer ingreso del equipo: aun no tiene servicios registrados.</td></tr>
                </c:if>
                </tbody>
            </table>
        </div>
    </div>
</c:if>

<c:if test="${empty equipo and not empty param.idEquipo}">
    <div class="alert alert-warning">El equipo indicado no existe.</div>
</c:if>

<%@ include file="/comun/pie.jsp" %>
