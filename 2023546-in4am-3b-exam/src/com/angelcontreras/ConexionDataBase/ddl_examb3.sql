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
create procedure sp_editar_usuarios(in id_usuarios_p int,
									in nombreCompleto_p varchar(100),
									in username_p varchar(50),
									in email_p varchar(100),
									in password_p varchar (50)	
									)
begin
    update Usuarios 
    set nombreCompleto = nombreCompleto_p, 
        username = username_p, 
        email = email_p,
        password = password_p 
    WHERE id_usuarios = id_usuarios_p; 
end $$
delimiter ;

#ELIMINAR
delimiter $$
	create procedure sp_eliminar_usuario (in id_usuarios_p int )
    begin
		delete from Usuarios
        where id_usuarios = id_usuarios_p;
    end$$
delimiter ; 

create table Contactos (
	id_contacto int auto_increment primary key,
    nombre varchar(100) not null,
    telefono varchar(20) not null,
    correo varchar(100),
    direccion varchar(150),
    id_usuarios int not null,
    foreign key (id_usuarios)
		references Usuarios (id_usuarios) on delete cascade
);

#CREAR
delimiter $$
	create procedure sp_crear_contacto (in nombre_p varchar(100),
										in telefono_p varchar(20),
                                        in correo_p varchar(100),
                                        in direccion_p varchar(150),
                                        in id_usuarios_p int)
	begin
		insert into Contactos (nombre, telefono, correo, direccion, id_usuarios)
        values (nombre_p, telefono_p, correo_p,  direccion_p, id_usuarios_p);
    end$$
delimiter ;

#LEER
delimiter $$
	create procedure sp_leer_contactos_por_usuario(in id_usuarios_p int)
    begin
		select id_contacto, nombre, telefono, correo, direccion from Contactos
        where id_usuarios = id_usuarios_p;
    end$$
delimiter ;

#EDITAR
delimiter $$
create procedure sp_editar_contactos(in id_contacto_p int,
									in nombre_p varchar(100),
									in telefono_p varchar(20),
									in correo_p varchar(100),
									in direccion_p varchar(150))
begin
    update Contactos 
    set nombre = nombre_p, 
        telefono = telefono_p, 
        correo = correo_p,
        direccion = direccion_p 
    WHERE id_contacto = id_contacto_p; 
end $$
delimiter ;

#ELIMINAR
delimiter $$
	create procedure sp_eliminar_contacto(in id_contacto_p int)
    
    begin
		delete from Contactos
        where id_contacto = id_contacto_p;
    end$$
delimiter ;





