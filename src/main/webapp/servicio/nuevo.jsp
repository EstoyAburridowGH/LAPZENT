<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="titulo" value="Nuevo servicio" />
<%@ include file="/comun/cabecera.jsp" %>
<%@ include file="/comun/mensajes.jsp" %>

<div class="page-head">
    <div>
        <h1>Nuevo servicio tecnico</h1>
        <p>CU08 - El servicio y su diagnostico inicial se guardan en una sola transaccion.</p>
    </div>
    <a class="btn btn-secondary" href="${pageContext.request.contextPath}/consulta?type=consulta">Volver</a>
</div>

<c:if test="${empty clientes or empty tecnicos}">
    <div class="alert alert-warning">
        Para registrar un servicio debe existir al menos un cliente con equipos y un tecnico activo.
    </div>
</c:if>

<div class="card">
    <form action="${pageContext.request.contextPath}/servicio" method="post" data-validar>
        <input type="hidden" name="accion" value="guardar">

        <div class="grid-form">
            <div class="form-group">
                <label for="cliente">Cliente *</label>
                <select id="cliente" class="form-control" name="idCliente"
                        onchange="cargarEquipos(this.value)" required>
                    <option value="">Seleccione un cliente</option>
                    <c:forEach var="cli" items="${clientes}">
                        <c:if test="${cli.estado == 'A'}">
                            <option value="${cli.idCliente}" ${param.idCliente == cli.idCliente ? 'selected' : ''}>
                                ${cli.documento} - ${cli.nombreCompleto}
                            </option>
                        </c:if>
                    </c:forEach>
                </select>
            </div>

            <div class="form-group">
                <label for="equipo">Equipo *</label>
                <select id="equipo" class="form-control" name="idEquipo" required>
                    <option value="">Seleccione un equipo</option>
                    <c:forEach var="e" items="${equipos}">
                        <c:if test="${e.estado == 'A' and (empty param.idCliente or param.idCliente == e.idCliente)}">
                            <option value="${e.idEquipo}" ${param.idEquipo == e.idEquipo ? 'selected' : ''}>
                                ${e.descripcion}<c:if test="${not empty e.serie}"> - ${e.serie}</c:if>
                            </option>
                        </c:if>
                    </c:forEach>
                </select>
                <span class="muted">La lista se filtra automaticamente al elegir el cliente.</span>
            </div>

            <div class="form-group">
                <label for="idTecnico">Tecnico responsable *</label>
                <select id="idTecnico" class="form-control" name="idTecnico" required>
                    <option value="">Seleccione un tecnico</option>
                    <c:forEach var="tec" items="${tecnicos}">
                        <option value="${tec.idUsuario}" ${param.idTecnico == tec.idUsuario ? 'selected' : ''}>
                            ${tec.nombreCompleto}
                        </option>
                    </c:forEach>
                </select>
            </div>

            <div class="form-group">
                <label for="estadoInicial">Estado inicial</label>
                <input id="estadoInicial" class="form-control" type="text"
                       value="${estadoInicial}" readonly>
            </div>

            <div class="form-group full">
                <label for="fallaReportada">Falla reportada por el cliente *</label>
                <textarea id="fallaReportada" class="form-control" name="fallaReportada"
                          maxlength="300" required>${param.fallaReportada}</textarea>
            </div>

            <div class="form-group full">
                <label for="descripcion">Diagnostico inicial *</label>
                <textarea id="descripcion" class="form-control" name="descripcion"
                          maxlength="500" required>${param.descripcion}</textarea>
            </div>

            <div class="form-group full">
                <label for="accionRealizada">Accion realizada (opcional)</label>
                <textarea id="accionRealizada" class="form-control" name="accionRealizada"
                          maxlength="500">${param.accionRealizada}</textarea>
            </div>
        </div>

        <div class="form-actions">
            <button type="submit" class="btn btn-primary">Registrar servicio</button>
            <a class="btn btn-secondary" href="${pageContext.request.contextPath}/consulta?type=consulta">Cancelar</a>
        </div>
    </form>
</div>

<script>window.contexto = '${pageContext.request.contextPath}';</script>
<script src="${pageContext.request.contextPath}/js/ajax.js"></script>
<script src="${pageContext.request.contextPath}/js/validaciones.js"></script>
<%@ include file="/comun/pie.jsp" %>
