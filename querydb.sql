-- Base de datos creada en SQL Server
-- Data source configurado en WebSphere Application Server traditional V9.0

CREATE DATABASE DEVDB;
CREATE TABLE USERS(
	UserId INT PRIMARY KEY IDENTITY(1,1) NOT NULL,
	Nombre VARCHAR (40) NOT NULL,
	ApellidoP VARCHAR(40) NOT NULL,
	ApellidoM VARCHAR(40),
	Telefono VARCHAR (10),
	Email VARCHAR(40) NOT NULL,
	FechaNacimiento DATETIME,
	FechaAlta DATETIME,
	Validate VARCHAR(50) NOT NULL
);

