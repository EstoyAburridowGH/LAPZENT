<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="titulo" value="${usuarioForm.idUsuario == 0 ? 'Nuevo usuario' : 'Editar usuario'}" />
<%@ include file="/comun/cabecera.jsp" %>
<%@ include file="/comun/mensajes.jsp" %>

<div class="page-head">
    <div>
        <h1>${usuarioForm.idUsuario == 0 ? 'Nuevo usuario' : 'Editar usuario'}</h1>
        <p>CU03 - Asigne el rol que tendra el usuario en el sistema.</p>
    </div>
    <a class="btn btn-secondary" href="${pageContext.request.contextPath}/usuario?type=list">Volver</a>
</div>

<div class="card">
    <form action="${pageContext.request.contextPath}/usuario" method="post" data-validar>
        <input type="hidden" name="idUsuario" value="${usuarioForm.idUsuario}">

        <div class="grid-form">
            <div class="form-group">
                <label for="usuario">Nombre de usuario *</label>
                <input id="usuario" class="form-control" type="text" name="usuario"
                       value="${usuarioForm.usuario}" maxlength="30" required>
            </div>
            <div class="form-group">
                <label for="clave">Clave ${usuarioForm.idUsuario == 0 ? '*' : ''}</label>
                <c:choose>
                    <c:when test="${usuarioForm.idUsuario == 0}">
                        <input id="clave" class="form-control" type="password" name="clave"
                               maxlength="100" required>
                    </c:when>
                    <c:otherwise>
                        <input id="clave" class="form-control" type="password" name="clave"
                               maxlength="100" placeholder="Dejar vacio para conservar la clave actual">
                    </c:otherwise>
                </c:choose>
            </div>
            <div class="form-group">
                <label for="nombres">Nombres *</label>
                <input id="nombres" class="form-control" type="text" name="nombres"
                       value="${usuarioForm.nombres}" maxlength="60" required>
            </div>
            <div class="form-group">
                <label for="apellidos">Apellidos *</label>
                <input id="apellidos" class="form-control" type="text" name="apellidos"
                       value="${usuarioForm.apellidos}" maxlength="60" required>
            </div>
            <div class="form-group">
                <label for="idRol">Rol *</label>
                <select id="idRol" class="form-control" name="idRol" required>
                    <option value="">Seleccione un rol</option>
                    <c:forEach var="rol" items="${roles}">
                        <option value="${rol.idRol}" ${usuarioForm.idRol == rol.idRol ? 'selected' : ''}>
                            ${rol.nombre}
                        </option>
                    </c:forEach>
                </select>
            </div>
            <div class="form-group">
                <label for="estado">Estado</label>
                <select id="estado" class="form-control" name="estado">
                    <option value="A" ${empty usuarioForm.estado or usuarioForm.estado == 'A' ? 'selected' : ''}>Activo</option>
                    <option value="I" ${usuarioForm.estado == 'I' ? 'selected' : ''}>Inactivo</option>
                </select>
            </div>
        </div>

        <div class="form-actions">
            <button type="submit" class="btn btn-primary">Guardar</button>
            <a class="btn btn-secondary" href="${pageContext.request.contextPath}/usuario?type=list">Cancelar</a>
        </div>
    </form>
</div>

<script src="${pageContext.request.contextPath}/js/validaciones.js"></script>
<%@ include file="/comun/pie.jsp" %>
