<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" isErrorPage="true" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>LAPZENT - Error</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilos.css">
</head>
<body>
<div class="login-body">
    <div class="login-card">
        <div class="login-brand">LAP<span>ZENT</span></div>
        <p class="login-subtitle">Ocurrio un problema al procesar la solicitud.</p>
        <div class="alert alert-danger">
            Verifique que Tomcat este en ejecucion, que la base de datos LAPZENT exista
            y que las credenciales de conexion sean correctas.
        </div>
        <a class="btn btn-primary btn-block" href="${pageContext.request.contextPath}/principal.jsp">Volver al inicio</a>
    </div>
</div>
</body>
</html>
