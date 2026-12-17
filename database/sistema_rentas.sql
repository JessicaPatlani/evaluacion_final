--- tabla de los clientes
CREATE TABLE cliente (
	id_cliente INT PRIMARY KEY,
	nombre VARCHAR (20),
	apellido VARCHAR (30),
	direccion VARCHAR (50),
	fecha_nac DATE,
	telefono VARCHAR (10)
);

--- tabla de los vehiculos que tengo
CREATE TABLE vehiculo (
	id_vehiculo INT PRIMARY KEY,
	id_tipoVeh INTEGER NOT NULL,
	marca VARCHAR (20),
	modelo VARCHAR (20),
	disponibilidad BOOLEAN,
	estado_vehiculo VARCHAR (20),

	FOREIGN KEY (id_tipoVeh)
    REFERENCES tipo_vehiculo(id_tipoVeh)
);


--- un "catalogo" de mis tipos de vehiculos
CREATE TABLE tipo_vehiculo (
    id_tipoVeh SERIAL PRIMARY KEY,
    nombre_tipo VARCHAR(50) NOT NULL
);

--- drop table tipo_vehiculo

--- donde llevo el registro de los vehiculos que se han rentado 
CREATE TABLE renta (
	id_renta INT PRIMARY KEY,
	id_cliente INTEGER NOT NULL,
	id_vehiculo INTEGER NOT NULL,
	estado_renta VARCHAR (20),

	FOREIGN KEY (id_cliente)
    REFERENCES cliente(id_cliente),

	FOREIGN KEY (id_vehiculo)
    REFERENCES vehiculo(id_vehiculo)
	
);


--- aqui tambien lleva el registro pero solo que este es de las devoluciones
CREATE TABLE devolucion (
	id_devolucion INT PRIMARY KEY,
	id_renta INTEGER NOT NULL,

	FOREIGN KEY (id_renta)
	REFERENCES renta(id_renta)
);