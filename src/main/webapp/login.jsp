<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>LAPZENT - Inicio de sesion</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilos.css">
</head>
<body class="login-body">
    <div class="login-card">
        <div class="login-brand">LAP<span>ZENT</span></div>
        <p class="login-subtitle">Sistema de gestion de servicio tecnico</p>

        <c:if test="${param.cerrada == '1'}">
            <div class="alert alert-success">Sesion cerrada correctamente.</div>
        </c:if>
        <c:if test="${not empty error}">
            <div class="alert alert-danger">${error}</div>
        </c:if>

        <form action="${pageContext.request.contextPath}/login" method="post">
            <div class="form-group">
                <label for="usuario">Usuario</label>
                <input id="usuario" class="form-control" type="text" name="usuario"
                       value="${usuarioIngresado}" required autofocus autocomplete="username">
            </div>
            <div class="form-group">
                <label for="clave">Clave</label>
                <input id="clave" class="form-control" type="password" name="clave"
                       required autocomplete="current-password">
            </div>
            <button type="submit" class="btn btn-primary btn-block">Ingresar</button>
        </form>

        <div class="login-help">
            <strong>Usuarios de prueba</strong><br>
            admin / admin123 - recepcion / recepcion123 - juan.tecnico / tecnico123
        </div>
    </div>
</body>
</html>
