<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<!doctype html>
<html class="no-js" lang="en">
<head>
<title>Usuarios</title>
	<meta charset="utf-8">
	<meta http-equiv="X-UA-Compatible" content="IE=edge">
	<meta name="viewport" content="width=device-width, initial-scale=1">
	<title>Usuario nuevo</title>
	<link rel="stylesheet" href="//netdna.bootstrapcdn.com/bootstrap/3.1.1/css/bootstrap.min.css">
</head>
<body>
	<!-- Static navbar -->
	<div class="navbar navbar-default" role="navigation">
		<div class="container-fluid">
			<div class="navbar-header">
				<a class="navbar-brand"
					href="<%=request.getContextPath()%>/usuario/ver">Regresar</a>
			</div>
			<div class="navbar-collapse collapse">
				<ul class="nav navbar-nav navbar-right">
					<%-- <li class="active"><a href="<%=request.getContextPath()%>/usuario/new">Nuevo</a></li> --%>
				</ul>
			</div>
			<!--/.nav-collapse -->
		</div>
		<!--/.container-fluid -->
	</div>
	<h1>Registro de Usuario:</h1>

	<c:url var="guardar" value="/usuario/guardar"></c:url>
	<form:form action="${guardar}" commandName="usuario" method="POST">
		<div class="form-group">
			<label class="control-label col-sm-2" for="nombre">Nombre:</label>
			<div class="col-sm-10">				
				<form:input path="nombre" type="text" maxlength="40" class="form-control" placeholder="Ingresa tu nombre."/>
				<form:errors path="nombre" class="error"></form:errors>
			</div>
		</div>
		<div class="form-group">
			<label class="control-label col-sm-2" for="apellidoP">Apellido Paterno:</label>
			<div class="col-sm-10">				
				<form:input path="apellidoP" type="text" maxlength="40" class="form-control" placeholder="Ingresa tu apellido paterno."/>
				<form:errors path="apellidoP" class="error"></form:errors>				
			</div>			
		</div>
		<div class="form-group">
			<label class="control-label col-sm-2" for="apellidoM">Apellido Materno:</label>
			<div class="col-sm-10">				
				<form:input path="apellidoM" type="text" maxlength="40" class="form-control" placeholder="Ingresa tu apellido materno."/>
				<form:errors path="apellidoM" class="error"></form:errors>				
			</div>			
		</div>
		<div class="form-group">
			<label class="control-label col-sm-2" for="telefono">Telefono:</label>
			<div class="col-sm-10">				
				<form:input path="telefono" type="text" maxlength="10" class="form-control" placeholder="Ingresa tu telefono."/>
				<form:errors path="telefono" class="error"></form:errors>
			</div>
		</div>
		<div class="form-group">
			<label class="control-label col-sm-2" for="email">Correo:</label>
			<div class="col-sm-10">				
				<form:input path="email" type="email" maxlength="40" class="form-control" placeholder="Ingresa tu correo."/>
				<form:errors path="email" class="error"></form:errors>
			</div>
		</div>
		<div class="form-group">
			<label class="control-label col-sm-2" for="fechaNacimiento">Fecha de Nacimiento:</label>
			<div class="col-sm-10">				
				<form:input path="fechaNacimiento" type="date" class="form-control" pattern="yyyy/MM/dd"/>
				<form:errors path="fechaNacimiento" class="error"></form:errors>
			</div>
		</div>
		<div class="form-group">
			<label class="control-label col-sm-2" for="validate">Contraseña:</label>
			<div class="col-sm-10">				
				<form:input path="validate" type="text" maxlength="40" class="form-control" placeholder="Ingresa tu contraseña."/>
				<form:errors path="validate" class="error"></form:errors>
			</div>
		</div>


		<div class="form-group">
			<div class="col-sm-offset-2 col-sm-10">
				<button type="submit" class="btn btn-default">Guardar</button>
			</div>
		</div>
	</form:form>

	<script src="https://ajax.googleapis.com/ajax/libs/jquery/1.11.0/jquery.min.js"></script>
	<script src="//netdna.bootstrapcdn.com/bootstrap/3.1.1/js/bootstrap.min.js"></script>
</body>
</html>