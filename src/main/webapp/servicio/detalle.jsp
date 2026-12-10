<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib prefix="lz" uri="http://lapzent.cibertec/tags" %>
<c:set var="titulo" value="Detalle del servicio" />
<%@ include file="/comun/cabecera.jsp" %>
<%@ include file="/comun/mensajes.jsp" %>

<div class="page-head">
    <div>
        <h1>Servicio N° ${servicio.idServicio}</h1>
        <p>Detalle del servicio tecnico y su diagnostico.</p>
    </div>
    <a class="btn btn-secondary" href="${pageContext.request.contextPath}/consulta?type=consulta">Volver</a>
</div>

<div class="card">
    <div class="card-header">
        <h2>Datos generales</h2>
        <lz:estado valor="${servicio.nombreEstado}" />
    </div>
    <dl class="detail-grid">
        <div>
            <dt>Cliente</dt>
            <dd>${servicio.nombreCliente} (${servicio.documentoCliente})</dd>
        </div>
        <div>
            <dt>Equipo</dt>
            <dd>${servicio.equipoDescripcion}</dd>
        </div>
        <div>
            <dt>Serie</dt>
            <dd>${servicio.serie}</dd>
        </div>
        <div>
            <dt>Tecnico responsable</dt>
            <dd>${servicio.nombreTecnico}</dd>
        </div>
        <div>
            <dt>Fecha de ingreso</dt>
            <dd><fmt:formatDate value="${servicio.fechaIngreso}" pattern="dd/MM/yyyy HH:mm" /></dd>
        </div>
        <div>
            <dt>Fecha de entrega</dt>
            <dd>
                <c:choose>
                    <c:when test="${empty servicio.fechaEntrega}">Pendiente</c:when>
                    <c:otherwise><fmt:formatDate value="${servicio.fechaEntrega}" pattern="dd/MM/yyyy HH:mm" /></c:otherwise>
                </c:choose>
            </dd>
        </div>
        <div class="full">
            <dt>Falla reportada</dt>
            <dd>${servicio.fallaReportada}</dd>
        </div>
        <div class="full">
            <dt>Diagnostico inicial</dt>
            <dd>${servicio.descripcionDiagnostico}</dd>
        </div>
        <div class="full">
            <dt>Accion realizada</dt>
            <dd>${empty servicio.accionRealizada ? 'Pendiente' : servicio.accionRealizada}</dd>
        </div>
    </dl>
</div>

<div class="card">
    <div class="card-header"><h2>Actualizar estado de atencion</h2></div>
    <form action="${pageContext.request.contextPath}/servicio" method="post">
        <input type="hidden" name="accion" value="estado">
        <input type="hidden" name="idServicio" value="${servicio.idServicio}">
        <div class="filter-grid">
            <div class="form-group">
                <label for="idEstado">Nuevo estado</label>
                <select id="idEstado" class="form-control" name="idEstado">
                    <c:forEach var="estado" items="${estados}">
                        <option value="${estado.idEstado}" ${servicio.idEstado == estado.idEstado ? 'selected' : ''}>
                            ${estado.nombre}
                        </option>
                    </c:forEach>
                </select>
            </div>
            <div class="form-group">
                <button type="submit" class="btn btn-primary">Actualizar estado</button>
            </div>
        </div>
    </form>
</div>

<%@ include file="/comun/pie.jsp" %>
