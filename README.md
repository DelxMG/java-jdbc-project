# Java JDBC Project

Proyecto en Java orientado a practicar **acceso a datos con JDBC** y el uso del **patrón DAO**, trabajando con **relaciones entre tablas** en una base de datos relacional.


## Objetivo del proyecto

Este proyecto se ha desarrollado para **aplicar de forma práctica los conocimientos adquiridos** sobre:

- Comunicación entre Java y bases de datos relacionales mediante **JDBC**
- Diseño de una **arquitectura por capas**
- Uso del **patrón DAO** para aislar el acceso a datos
- Gestión de **relaciones entre entidades**


## Tecnologías

- Java  
- JDBC  
- Maven  
- Base de datos relacional (PostgreSQL)  
- JSON (importación / exportación)  



## Descripción

La aplicación gestiona distintas entidades relacionadas (`Cliente`, `Pedido`, `Producto`, `Comercial`, `Repartidor`, etc.), aplicando:

- Relaciones **1:1** (`Cliente` – `DetalleCliente`)
- Relaciones **1:N** (`Cliente` – `Pedido`)
- Relaciones **N:M** (`Pedido` – `Producto`)
- Separación clara entre modelo, acceso a datos y lógica de servicio

Incluye un **menú de consola** (`DemoRelaciones`) para probar inserciones, búsquedas, listados y borrados.



### Capas principales

- **Modelo**: representa las tablas de la base de datos.  
- **DAO**: contiene el SQL y el acceso JDBC.  
- **Service**: coordina operaciones que implican varios DAO.  
- **Presentación**: controla la interacción con el usuario (consola / vista auxiliar).

Cada capa conoce únicamente a la inmediatamente inferior.


## Importación y exportación JSON

El proyecto permite:

- Exportar una “foto” completa de la base de datos a un archivo JSON
- Importar el JSON respetando el orden correcto de inserción según claves foráneas

Esto facilita pruebas, reinicios de la base de datos y verificación de integridad referencial.
