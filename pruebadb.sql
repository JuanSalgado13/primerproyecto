create database prueba;
use prueba;
create table usuarios(
id int auto_increment not null primary key, 
clave varchar(255), 
correo varchar(255), 
fecha_creacion datetime(6), 
nombre varchar(255));