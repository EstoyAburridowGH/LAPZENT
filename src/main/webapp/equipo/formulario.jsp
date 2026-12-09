<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="titulo" value="${equipo.idEquipo == 0 ? 'Nuevo equipo' : 'Editar equipo'}" />
<%@ include file="/comun/cabecera.jsp" %>
<%@ include file="/comun/mensajes.jsp" %>

<div class="page-head">
    <div>
        <h1>${equipo.idEquipo == 0 ? 'Nuevo equipo' : 'Editar equipo'}</h1>
        <p>CU02 - El equipo debe estar asociado a un cliente registrado.</p>
    </div>
    <a class="btn btn-secondary" href="${pageContext.request.contextPath}/equipo?type=list">Volver</a>
</div>

<div class="card">
    <form action="${pageContext.request.contextPath}/equipo" method="post" data-validar>
        <input type="hidden" name="idEquipo" value="${equipo.idEquipo}">

        <div class="grid-form">
            <div class="form-group full">
                <label for="idCliente">Cliente propietario *</label>
                <select id="idCliente" class="form-control" name="idCliente" required>
                    <option value="">Seleccione un cliente</option>
                    <c:forEach var="cli" items="${clientes}">
                        <option value="${cli.idCliente}" ${equipo.idCliente == cli.idCliente ? 'selected' : ''}>
                            ${cli.documento} - ${cli.nombreCompleto}${cli.estado == 'I' ? ' (inactivo)' : ''}
                        </option>
                    </c:forEach>
                </select>
            </div>
            <div class="form-group">
                <label for="tipo">Tipo *</label>
                <input id="tipo" class="form-control" type="text" name="tipo"
                       value="${equipo.tipo}" list="tiposEquipo" maxlength="30" required>
                <datalist id="tiposEquipo">
                    <option value="Laptop"></option>
                    <option value="Desktop"></option>
                    <option value="Impresora"></option>
                    <option value="Monitor"></option>
                    <option value="Otro"></option>
                </datalist>
            </div>
            <div class="form-group">
                <label for="marca">Marca *</label>
                <input id="marca" class="form-control" type="text" name="marca"
                       value="${equipo.marca}" maxlength="40" required>
            </div>
            <div class="form-group">
                <label for="modelo">Modelo</label>
                <input id="modelo" class="form-control" type="text" name="modelo"
                       value="${equipo.modelo}" maxlength="40">
            </div>
            <div class="form-group">
                <label for="serie">Serie</label>
                <input id="serie" class="form-control" type="text" name="serie"
                       value="${equipo.serie}" maxlength="50">
            </div>
            <div class="form-group">
                <label for="estado">Estado</label>
                <select id="estado" class="form-control" name="estado">
                    <option value="A" ${empty equipo.estado or equipo.estado == 'A' ? 'selected' : ''}>Activo</option>
                    <option value="I" ${equipo.estado == 'I' ? 'selected' : ''}>Inactivo</option>
                </select>
            </div>
        </div>

        <div class="form-actions">
            <button type="submit" class="btn btn-primary">Guardar</button>
            <a class="btn btn-secondary" href="${pageContext.request.contextPath}/equipo?type=list">Cancelar</a>
        </div>
    </form>
</div>

<script src="${pageContext.request.contextPath}/js/validaciones.js"></script>
<%@ include file="/comun/pie.jsp" %>
