# Sistema de Pedidos de Comida Delivery

## Descripción

Este proyecto fue desarrollado como trabajo final para la materia Laboratorio de Software.

La aplicación consiste en un sistema de gestión de pedidos para un servicio de comida delivery, permitiendo administrar comidas, clientes y pedidos mediante una API REST desarrollada con Spring Boot.

Además, se implementó el patrón de diseño Strategy para gestionar diferentes métodos de pago y tipos de entrega.

---

## Objetivos del Proyecto

* Aplicar Programación Orientada a Objetos.
* Implementar una arquitectura MVC.
* Desarrollar operaciones CRUD completas.
* Utilizar persistencia de datos con SQLite.
* Aplicar el patrón de diseño Strategy.
* Construir una API REST utilizando Spring Boot.

---

## Tecnologías Utilizadas

* Java 21
* Spring Boot
* Spring Data JPA
* Hibernate
* SQLite
* Maven
* Bruno (pruebas de API)
* Visual Studio Code

---

## Arquitectura del Proyecto

El proyecto fue organizado utilizando la arquitectura MVC.

### Model

Contiene las entidades del sistema:

* Cliente
* Comida
* Pedido

### Controller

Gestiona las solicitudes HTTP de la API.

* ClienteController
* ComidaController
* PedidoController

### Service

Contiene la lógica de negocio.

* ClienteService
* ComidaService
* PedidoService

### Repository

Gestiona el acceso a la base de datos mediante Spring Data JPA.

* ClienteRepository
* ComidaRepository
* PedidoRepository

### Strategy

Implementa diferentes comportamientos para pagos y entregas.

#### Pago

* PagoEfectivo
* PagoTarjeta

#### Delivery

* DeliveryMoto
* DeliveryRetiroLocal

---

## Entidades Principales

### Cliente

Representa a los clientes del sistema.

Atributos:

* id
* nombre
* direccion
* telefono

### Comida

Representa los productos disponibles.

Atributos:

* id
* nombre
* precio
* categoria

### Pedido

Representa un pedido realizado por un cliente.

Atributos:

* id
* total
* metodoPago
* tipoDelivery

Relaciones:

* Un pedido pertenece a un cliente.
* Un pedido puede contener varias comidas.

---

## Operaciones CRUD

### Comidas

* POST /comidas
* GET /comidas
* GET /comidas/{id}
* PUT /comidas/{id}
* DELETE /comidas/{id}

### Clientes

* POST /clientes
* GET /clientes
* GET /clientes/{id}
* PUT /clientes/{id}
* DELETE /clientes/{id}

### Pedidos

* POST /pedidos
* GET /pedidos
* GET /pedidos/{id}
* PUT /pedidos/{id}
* DELETE /pedidos/{id}

---

## Patrón de Diseño Strategy

Se implementó el patrón Strategy para desacoplar las distintas formas de pago y entrega.

### Métodos de Pago

* Efectivo
* Tarjeta

### Métodos de Entrega

* Delivery en Moto
* Retiro en Local

Esta implementación permite agregar nuevas estrategias sin modificar el código existente.

---

## Base de Datos

Se utilizó SQLite como motor de base de datos para almacenar la información de clientes, comidas y pedidos.

La persistencia de datos se realiza mediante Spring Data JPA y Hibernate.

---

## Pruebas

Las pruebas de la API fueron realizadas utilizando Bruno.

Se verificó el correcto funcionamiento de todas las operaciones CRUD y de las estrategias de pago y entrega.

---

## Autor

Proyecto desarrollado por ELIANA NATASHA CARDOSO

Materia: Laboratorio de Software

Carrera:Licenciatura en Gestion de Tecnologias de la Informacion

Profesor: Lic Leandro Alvarez

Año:2026
