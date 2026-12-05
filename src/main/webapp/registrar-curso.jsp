<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
<%  

	request.setCharacterEncoding("UTF-8");
	// 1. Datos de ejemplo 
	String[][] cursos = {
			{"1", "2414", "Seguridad  de Aplicaciones", "Intermedio", "Jose Gomez"},
			{"2", "1056", "Desarrollo de Aplicaciones Móviles I", "Avanzado", "Diana Vera"},
			{"3", "7878", "Programación Orientada a Objetos I", "Intermedio", "Julio Sanchez"},
			{"4", "2404", "Pruebas de Software", "Intermedio", "Carlos Gomez"}
	};
	// 2. Leeemos lo que el usuario va a colocar en el formulario 
	String codigo = request.getParameter("codigo");
	String nombre = request.getParameter("nombre");
	String nivel = request.getParameter("nivel");
	String profesor = request.getParameter("profesor");
	
	
	// 3. Envio el formulario datos? (la primera bes que se abre la web el codigo es null ))
	boolean enviado = codigo !=null && !codigo.isEmpty();
	
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Registrar Cursos</title>
</head>
<body>
	<h2>Registrar Cursos</h2>
	
	
	<form action="registrar-curso.jsp" method="get">
		<p>Codigo: <input type="text" name="codigo"/> </p>
		<p>Nombre: <input type="text" name="nombre"/> </p>
		<p>Nivel: <input type="text" name="nivel"/> </p>
		<p>Profesor: <input type="text" name="profesor"/> </p>
		<input type="submit" name="Enviar Datos"/>
	</form>
	<br>
	<table border=1>
		<tr>
			<th>Id</th>
			<th>Codigo</th>
			<th>Nombre</th>
			<th>Nivel</th>
			<th>Profesor</th>
			<th>Acciones</th>
		</tr>
		<%-- 4. Una fila para cada curso --%>
		<% for (String[] c: cursos){ %>
		<tr>
			<td><%= c[0] %> </td>
			<td><%= c[1] %> </td>
			<td><%= c[2] %> </td>
			<td><%= c[3] %> </td>
			<td><%= c[4] %> </td>
			<td><button> Editar </button> <button> Eliminar </button> </td>
		</tr>
		<%} %>
		<%-- 5. Si el usuario envio datos, mostramos como una fila nueva --%>
		<% if (enviado) { %>
		<tr>
			<td><%= cursos.length + 1 %> </td>
			<td><%= codigo %> </td>
			<td><%= nombre %> </td>
			<td><%= nivel %> </td>
			<td><%= profesor %> </td>
			<td><button> Editar </button> <button> Eliminar </button> </td>
		</tr>
		<%} %>
		
	</table>
</body>
</html>