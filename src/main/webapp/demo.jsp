<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
<%@ page import="java.time.LocalDateTime, java.time.format.DateTimeFormatter" %>

<%!
	private String saludar (String nombre){
		return "Hola, "+ nombre; 
	}
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h1>HOLA DESDE DEMO JSP 1 </h1>
	<!--  COMENTARIO HTML  -->
	<%--- SCRIPTLET: Codgio Java que se ejecuta en el servidor --%>
	<%
		String curso = "Lenguajes de Programacion I";
		String fecha = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
	%>
	<%--- EXPRESIONES: imprmir valores dentro de HTML --%>
	<p><%= saludar("Cibertec") %></p>
	<p>Curso: <strong><%=curso %></strong></p>
	<p>Fecha y hora del servidor: <strong><%=fecha %></strong></p>
	
	<h3> Tabla del 5 (genarada por un for)</h3>
	<ul>
	<%  for (int i=1; i <=10; i++) { %>
		<li> 5 x <%= i %> = <%= 5*i %> %>
	<%  } %>
	</ul>
	
	
</body>
</html>