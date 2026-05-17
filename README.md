# Simulador de Supermercado con Concurrencia en Java
## SUPERMERCADO SURTIPOBRE DONDE LA PLATA SI ALCANZA!

## Descripción

Aplicación desarrollada en Java que simula el proceso de cobro en una cadena de supermercados utilizando programación orientada a objetos, concurrencia e integración con MySQL.

El sistema permite ejecutar múltiples cajas registradoras funcionando simultáneamente mediante hilos (Threads), simulando el comportamiento real de un supermercado.

---

# Objetivos del Proyecto

- Aplicar programación orientada a objetos.
- Implementar concurrencia e hilos en Java.
- Integrar Java con MySQL usando JDBC.
- Simular múltiples cajeros trabajando simultáneamente.
- Gestionar ventas, productos, clientes y pagos.
- Mostrar consultas y resultados visualmente.

---

---

# Funcionalidades

## Simulación de cajas registradoras

- Procesamiento simultáneo de múltiples clientes.
- Múltiples cajeros trabajando concurrentemente.
- Simulación del tiempo de procesamiento de productos.
- Cálculo del tiempo total de compra.

## Base de datos MySQL

El sistema incluye:

- Tabla cliente
- Tabla producto
- Tabla cajero
- Tabla caja
- Tabla venta
- Tabla detalle_venta
- Tabla pago
- Tabla auditoria

---

# Funciones SQL Implementadas

- Consultas SQL
- Subconsultas
- Vista factura
- Procedimiento almacenado registrar_venta
- Trigger trg_descontar_stock

---

# Arquitectura del Proyecto

El proyecto está organizado en paquetes:

- conexion
- modelo
- dao
- controlador
- vista
- hilos
- util

---

# Buenas Prácticas Aplicadas

- Programación orientada a objetos
- Encapsulamiento
- Patrón DAO
- PreparedStatement
- Manejo de excepciones
- Separación de responsabilidades
- Uso de hilos con Runnable
- Uso de MVC básico

---

# Concurrencia

La concurrencia fue implementada utilizando Threads y Runnable.

Cada cajera funciona como un hilo independiente, permitiendo que múltiples cajas procesen clientes al mismo tiempo.

Esto reduce el tiempo total de atención y mejora la eficiencia del sistema.

---

# Interfaz Gráfica

La aplicación incluye interfaz gráfica desarrollada con Java Swing.

Permite:

- Visualizar cajas registradoras
- Ejecutar simulaciones
- Consultar información desde MySQL
- Mostrar resultados en tablas

---

# Autor: Angela Alean Acuña

Proyecto académico desarrollado en Java y MySQL.
