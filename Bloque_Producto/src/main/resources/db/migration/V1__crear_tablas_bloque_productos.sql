CREATE TABLE categoria (
   id_categoria INT AUTO_INCREMENT PRIMARY KEY,
   nombre_categoria VARCHAR(30) NOT NULL,
   categorias_id INT NOT NULL
);

CREATE TABLE categorias (
   id_categorias INT AUTO_INCREMENT PRIMARY KEY
);

CREATE TABLE imagen (
   id_imagen INT AUTO_INCREMENT PRIMARY KEY,
   nombre_imagen VARCHAR(30) NOT NULL,
   producto_id INT NOT NULL
);

CREATE TABLE marca (
   id_marca INT AUTO_INCREMENT PRIMARY KEY,
   nombre_marca VARCHAR(30) NOT NULL,
   marcas_id INT NOT NULL
);

CREATE TABLE marcas (
   id_marcas INT AUTO_INCREMENT PRIMARY KEY
);

CREATE TABLE producto (
   id_producto INT AUTO_INCREMENT PRIMARY KEY,
   nombre_producto VARCHAR(30) NOT NULL,
   precio DOUBLE NOT NULL,
   descripcion_producto VARCHAR(100) NOT NULL,
   stock INT NOT NULL,
   marcas_id INT NOT NULL,
   categorias_id INT NOT NULL,
   productos_id INT NOT NULL
);

CREATE TABLE productos (
   id_productos INT AUTO_INCREMENT PRIMARY KEY,
   id_detalle_boleta INT NOT NULL
);

ALTER TABLE imagen 
ADD CONSTRAINT fk_imagen_producto 
FOREIGN KEY (producto_id) REFERENCES producto(id_producto);