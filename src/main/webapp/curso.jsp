<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Cusos Disponibles</title>
</head>
<body>
	<h2>Cursos Disponibles</h2>
	<table border=1>
		<tr>
			<th>Id</th>
			<th>Codigo</th>
			<th>Nombre</th>
			<th>Nivel</th>
			<th>Profesor</th>
			<th>Acciones</th>
		</tr>
		<tr>
			<td>1</td>
			<td>2414</td>
			<td>Seguridad de Aplicaciones</td>
			<td>Intermedio</td>
			<td>Jose Gomez</td>
			<td><button>Editar</button> <button> Eliminiar </button></td>
		</tr>
		<tr>
	      <td>2</td>
	      <td>1956</td>
	      <td>Desarrollo de Aplicaciones Móviles I</td>
	      <td>Avanzado</td>
	      <td>Diana Vera</td>
	      <td><button>Editar</button> <button>Eliminar</button></td>
	    </tr>
	    <tr>
	      <td>3</td>
	      <td>7878</td>
	      <td>Programación Orientada a Objetos I</td>
	      <td>Intermedio</td>
	      <td>Julio Sanchez</td>
	      <td><button>Editar</button> <button>Eliminar</button></td>
	    </tr>
	</table>
	
	
	<form action="registar-curso.jsp" method="get">
		<input type="text" name="codigo"/>
		<input type="submit" name="Enviar Datos"/>
	</form>
	
</body>
</html>