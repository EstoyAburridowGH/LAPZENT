<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="titulo" value="Clientes" />
<%@ include file="/comun/cabecera.jsp" %>
<%@ include file="/comun/mensajes.jsp" %>

<div class="page-head">
    <div>
        <h1>Clientes</h1>
        <p>CU01 - Registro, consulta, modificacion y baja de clientes.</p>
    </div>
    <a class="btn btn-primary" href="${pageContext.request.contextPath}/cliente?type=nuevo">Nuevo cliente</a>
</div>

    <div class="table-wrap">
        <table>
            <thead>
            <tr>
                <th>Documento</th>
                <th>Cliente</th>
                <th>Telefono</th>
                <th>Correo</th>
                <th class="num">Equipos</th>
                <th>Estado</th>
                <th>Acciones</th>
            </tr>
            </thead>
            <tbody>
            <c:forEach var="cliente" items="${clientes}">
                <tr>
                    <td>${cliente.documento}</td>
                    <td>${cliente.nombreCompleto}</td>
                    <td>${cliente.telefono}</td>
                    <td>${cliente.correo}</td>
                    <td class="num">${cliente.totalEquipos}</td>
                    <td>
                        <span class="badge ${cliente.estado == 'A' ? 'badge-activo' : 'badge-inactivo'}">
                            ${cliente.estado == 'A' ? 'Activo' : 'Inactivo'}
                        </span>
                    </td>
                    <td class="actions">
                        <a class="btn btn-secondary btn-sm"
                           href="${pageContext.request.contextPath}/cliente?type=editar&id=${cliente.idCliente}">Editar</a>
                        <a class="btn btn-danger btn-sm"
                           href="${pageContext.request.contextPath}/cliente?type=eliminar&id=${cliente.idCliente}"
                           data-confirm="Dar de baja al cliente ${cliente.nombreCompleto}?">Dar de baja</a>
                    </td>
                </tr>
            </c:forEach>
            <c:if test="${empty clientes}">
                <tr><td colspan="7" class="empty">No hay clientes registrados.</td></tr>
            </c:if>
            </tbody>
        </table>
    </div>

<script src="${pageContext.request.contextPath}/js/validaciones.js"></script>
<%@ include file="/comun/pie.jsp" %>
