<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="titulo" value="Usuarios" />
<%@ include file="/comun/cabecera.jsp" %>
<%@ include file="/comun/mensajes.jsp" %>

<div class="page-head">
    <div>
        <h1>Usuarios y roles</h1>
        <p>CU03 - Solo el Administrador puede gestionar usuarios y tecnicos.</p>
    </div>
    <a class="btn btn-primary" href="${pageContext.request.contextPath}/usuario?type=nuevo">Nuevo usuario</a>
</div>

    <div class="table-wrap">
        <table>
            <thead>
            <tr>
                <th>Usuario</th>
                <th>Nombre completo</th>
                <th>Rol</th>
                <th>Estado</th>
                <th>Acciones</th>
            </tr>
            </thead>
            <tbody>
            <c:forEach var="u" items="${usuarios}">
                <tr>
                    <td>${u.usuario}</td>
                    <td>${u.nombreCompleto}</td>
                    <td>${u.nombreRol}</td>
                    <td>
                        <span class="badge ${u.estado == 'A' ? 'badge-activo' : 'badge-inactivo'}">
                            ${u.estado == 'A' ? 'Activo' : 'Inactivo'}
                        </span>
                    </td>
                    <td class="actions">
                        <a class="btn btn-secondary btn-sm"
                           href="${pageContext.request.contextPath}/usuario?type=editar&id=${u.idUsuario}">Editar</a>
                        <c:if test="${sessionScope.usuario.idUsuario != u.idUsuario}">
                            <a class="btn btn-danger btn-sm"
                               href="${pageContext.request.contextPath}/usuario?type=eliminar&id=${u.idUsuario}"
                               data-confirm="Dar de baja al usuario ${u.usuario}?">Dar de baja</a>
                        </c:if>
                    </td>
                </tr>
            </c:forEach>
            <c:if test="${empty usuarios}">
                <tr><td colspan="5" class="empty">No hay usuarios registrados.</td></tr>
            </c:if>
            </tbody>
        </table>
    </div>

<script src="${pageContext.request.contextPath}/js/validaciones.js"></script>
<%@ include file="/comun/pie.jsp" %>
