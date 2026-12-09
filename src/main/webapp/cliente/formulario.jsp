<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="titulo" value="${cliente.idCliente == 0 ? 'Nuevo cliente' : 'Editar cliente'}" />
<%@ include file="/comun/cabecera.jsp" %>
<%@ include file="/comun/mensajes.jsp" %>

<div class="page-head">
    <div>
        <h1>${cliente.idCliente == 0 ? 'Nuevo cliente' : 'Editar cliente'}</h1>
        <p>CU01 - Los campos marcados son obligatorios.</p>
    </div>
    <a class="btn btn-secondary" href="${pageContext.request.contextPath}/cliente?type=list">Volver</a>
</div>

<div class="card">
    <form action="${pageContext.request.contextPath}/cliente" method="post" data-validar>
        <input type="hidden" name="idCliente" value="${cliente.idCliente}">

        <div class="grid-form">
            <div class="form-group">
                <label for="documento">Documento *</label>
                <input id="documento" class="form-control" type="text" name="documento"
                       value="${cliente.documento}" maxlength="15" required>
            </div>
            <div class="form-group">
                <label for="telefono">Telefono</label>
                <input id="telefono" class="form-control" type="text" name="telefono"
                       value="${cliente.telefono}" maxlength="15">
            </div>
            <div class="form-group">
                <label for="nombres">Nombres *</label>
                <input id="nombres" class="form-control" type="text" name="nombres"
                       value="${cliente.nombres}" maxlength="60" required>
            </div>
            <div class="form-group">
                <label for="apellidos">Apellidos *</label>
                <input id="apellidos" class="form-control" type="text" name="apellidos"
                       value="${cliente.apellidos}" maxlength="60" required>
            </div>
            <div class="form-group">
                <label for="correo">Correo</label>
                <input id="correo" class="form-control" type="email" name="correo"
                       value="${cliente.correo}" maxlength="80">
            </div>
            <div class="form-group">
                <label for="estado">Estado</label>
                <select id="estado" class="form-control" name="estado">
                    <option value="A" ${empty cliente.estado or cliente.estado == 'A' ? 'selected' : ''}>Activo</option>
                    <option value="I" ${cliente.estado == 'I' ? 'selected' : ''}>Inactivo</option>
                </select>
            </div>
        </div>

        <div class="form-actions">
            <button type="submit" class="btn btn-primary">Guardar</button>
            <a class="btn btn-secondary" href="${pageContext.request.contextPath}/cliente?type=list">Cancelar</a>
        </div>
    </form>
</div>

<script src="${pageContext.request.contextPath}/js/validaciones.js"></script>
<%@ include file="/comun/pie.jsp" %>
