use exam_b3_in4am;
#CREAR
call sp_crear_usuario ("Angel Aaron Contreras Giron","LeeMalon","acontrearas-2023546@kinal.edu.gt","1234");
call sp_crear_usuario ("Omar Coutz","ousi","omarcoutz@gmail.com","5678");

call sp_crear_contacto ("Omar Contreras", "4754-5599", "omarconte@gmail.com", "Ciudad de guatemala, zona 2", 1);
call sp_crear_contacto ("sayurui", "4220-5599", "smariceli@gmail.com", "Ciudad de guatemala, zona 19", 2);

#LEER
call sp_leer_usuario();

call sp_leer_contactos_por_usuario(1);

#EDITAR
call sp_editar_usuarios (1,"Diego Josue Martinez Pirir", "Mxrtinezz", "dmartinez-2023116@kinal.edu.gt", "1111");

call sp_editar_contactos (1, "Carlos Alberto Perez", "5555-9999", "carlos.perez@gmail.com", "Zona 10, Guatemala");

#ELIMINAR
call sp_eliminar_usuario (1);

call sp_eliminar_contacto (1);