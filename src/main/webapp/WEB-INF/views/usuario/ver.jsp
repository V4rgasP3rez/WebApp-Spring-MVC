<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!doctype html>
<html class="no-js" lang="en">
<head>
<title>Usuarios</title>
 	<meta charset="utf-8">
	<meta http-equiv="X-UA-Compatible" content="IE=edge">
	<meta name="viewport" content="width=device-width, initial-scale=1">
	<title>Ver usuarios</title>
	<link rel="stylesheet" href="//netdna.bootstrapcdn.com/bootstrap/3.1.1/css/bootstrap.min.css">
</head>
<body>
	<!-- Static navbar -->
	<div class="navbar navbar-default" role="navigation">
		<div class="container-fluid">
			<div class="navbar-header">
				<a class="navbar-brand" href="<%=request.getContextPath()%>/home">Spring MVC</a>
			</div>
			<div class="navbar-collapse collapse">
				<ul class="nav navbar-nav navbar-right">
					<li class="active"><a href="<%=request.getContextPath()%>/usuario/nuevo">Nuevo</a></li>
				</ul>
			</div>
			<!--/.nav-collapse -->
		</div>
		<!--/.container-fluid -->
	</div>
	<h1>Lista de Usuarios:</h1>
	<div class="table-responsive">
		<table class="table">
			<thead>
				<th>Id</th>
				<th>Nombres</th>
				<th>Apellido paterno</th>
				<th>Apellido materno</th>
				<th>Telefono</th>
				<th>Correo</th>
				<th>Fecha de nacimiento</th>
				<th>Fecha de Alta</th>
				<th>Password</th>
			</thead>
			<c:forEach items="${usuarios}" var="user">
				<tr>
				
					<td>${user.userId}</td>
					<td>${user.nombre}</td>
					<td>${user.apellidoP}</td>
					<td>${user.apellidoM}</td>
					<td>${user.telefono}</td>
					<td>${user.email}</td>
					<td>${user.fechaNacimiento}</td>
					<td>${user.fechaAlta}</td>
					<td>${user.validate}</td>
				</tr>
			</c:forEach>
		</table>
	</div>

	<script src="https://ajax.googleapis.com/ajax/libs/jquery/1.11.0/jquery.min.js"></script>
	<script src="//netdna.bootstrapcdn.com/bootstrap/3.1.1/js/bootstrap.min.js"></script>
</body>
</html>