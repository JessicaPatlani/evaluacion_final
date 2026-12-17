--- meter valores para clientes 
INSERT INTO cliente (id_cliente, nombre, apellido, direccion, fecha_nac, telefono)
VALUES (2, 'Carlos', 'Peralta Sanchez', 'San Isidro', '1998-07-24', 5987032658);

SELECT *
FROM cliente


--- meter valores pero ahora para los tipos de vehiculos
--- primera esta antes de vehiculos para que cuando ya tenga mis tipos de vehiculos ya solo ponga su identificador
INSERT INTO tipo_vehiculo (id_tipoVeh, nombre_tipo)
VALUES (3, 'SUV');

SELECT *
FROM tipo_vehiculo



--- Ahora si ya meto valores a vehiculo porque cada tipo ya tiene su numero de identificador
INSERT INTO vehiculo (id_vehiculo, id_tipoVeh, marca, modelo, disponibilidad, estado_vehiculo)
VALUES (9, 3, 'Ford', 'Bronco', TRUE, 'disponible');

delete from vehiculo
where id_vehiculo = 7;

SELECT *
FROM vehiculo
