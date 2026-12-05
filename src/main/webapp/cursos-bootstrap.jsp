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
	
%>
<!DOCTYPE html>
<html>
<head>
	<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">
<meta charset="UTF-8">
<title>Cursos Disponible</title>
</head>
<body class="container mt-4">

	<h2> Cursos Disponibles <span class= "badge bg-seconday">Nuevo</span></h2>
	
	<div class="table-responsive">
		<table class="table table-success tabla-striped align-middle">
			<thead>
				<tr>
					<th>Id</th>
					<th>Codigo</th>
					<th>Nombre</th>
					<th>Nivel</th>
					<th>Profesor</th>
					<th>Acciones</th>
				</tr>
			</thead>
			<tbody>
				<% for (String[] c: cursos){ %>
				<tr>
					<td><%= c[0] %> </td>
					<td><%= c[1] %> </td>
					<td><%= c[2] %> </td>
					<td><%= c[3] %> </td>
					<td><%= c[4] %> </td>
					<td>
						<button class="btn btn-primary btn-sm"> Editar </button> 
						<button  class="btn btn-danger btn-sm"> Eliminar </button> 
					</td>
				</tr>
				<%} %>
			</tbody>
		</table>
	
	</div>
	
	<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js" integrity="sha384-FKyoEForCGlyvwx9Hj09JcYn3nv7wiPVlz7YYwJrWVcXK/BmnVDxM+D2scQbITxI" crossorigin="anonymous"></script>

</body>
</html>