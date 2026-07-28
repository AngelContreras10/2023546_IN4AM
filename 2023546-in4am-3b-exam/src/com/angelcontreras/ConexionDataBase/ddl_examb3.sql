drop database if exists exam_b3_in4am;
create database exam_b3_in4am;
use exam_b3_in4am;

create table Usuarios (
	id_usuarios int auto_increment primary key,
    nombreCompleto varchar(70),
    username varchar(70) not null,
    email varchar (100),
    password varchar (50)
);

#CRUD USUARIOS
#CREAR
delimiter $$
	create procedure sp_crear_usuario (in nombreCompleto_p varchar(70), in  username_p varchar(70),email_p varchar (100), password_p varchar (50) )
	begin
		insert into Usuarios ( nombreCompleto, username, email, password)
			values (nombreCompleto_p, username_p, email_p, password_p);
    end$$

delimiter ;

#LEER
delimiter $$
	create procedure sp_leer_usuario()
    begin
		select * from Usuarios;	
    end$$
delimiter ;

#EDITAR

delimiter $$
	create procedure sp_editar_usuarios (in nombreCompleto_p varchar(70), in  username_p varchar(70),email_p varchar (100), password_p varchar (50) )
    begin
		set nombreCompleto = nombreCompleto_p,
			username = username_p,
            email = email_p,
            password = password_p
        where id_usuarios = id_usuarios;
    end$$
delimiter ;

#ELIMINAR
delimiter $$
	create procedure sp_eliminar_usuario (in nombreCompleto_p varchar(70), in  username_p varchar(70),email_p varchar (100), password_p varchar (50) )
    begin
    
    end$$
delimiter ; 

