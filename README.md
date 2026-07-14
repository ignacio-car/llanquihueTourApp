# LlanquihueTourApp

## Descripción

LlanquihueTourApp es una aplicación desarrollada en Java que permite registrar y administrar distintas entidades relacionadas con una agencia de turismo. El programa fue desarrollado utilizando Programación Orientada a Objetos (POO), aplicando conceptos como herencia, interfaces, polimorfismo y colecciones.

La aplicación funciona mediante un menú interactivo utilizando `JOptionPane`, donde el usuario puede registrar información y visualizar los datos almacenados.

---

## Funcionalidades

* Registrar un guía turístico.
* Registrar un vehículo.
* Registrar un colaborador externo.
* Mostrar todas las entidades registradas.
* Validar el ingreso de datos.
* Salir del programa.

---

## Estructura del proyecto

```text
src
├── data
│   └── GestorEntidades.java
│
├── model
│   ├── Registrable.java
│   ├── Persona.java
│   ├── GuiaTuristico.java
│   ├── Vehiculo.java
│   └── ColaboradorExterno.java
│
└── ui
    └── Main.java
```

---

## Conceptos utilizados

Durante el desarrollo del proyecto se implementaron los siguientes conceptos:

* Programación Orientada a Objetos (POO).
* Herencia.
* Interfaces.
* Polimorfismo.
* Uso de `ArrayList`.
* Uso de `instanceof`.
* Validación de datos.
* Interfaz gráfica mediante `JOptionPane`.

---

## Funcionamiento

Al ejecutar el programa se muestra un menú con las siguientes opciones:

1. Agregar guía turístico.
2. Agregar vehículo.
3. Agregar colaborador externo.
4. Mostrar entidades registradas.
5. Salir.

Los datos ingresados son almacenados en una colección `ArrayList<Registrable>`, permitiendo recorrer todas las entidades utilizando polimorfismo.

---

## Validaciones

El programa realiza diversas validaciones para evitar errores durante la ejecución:

* No permite ingresar nombres vacíos.
* Valida que la edad sea un número.
* Verifica que la edad esté dentro del rango permitido.
* Impide registrar datos incompletos.
* Informa al usuario cuando una opción del menú no es válida.

---

## Tecnologías utilizadas

* Java
* IntelliJ IDEA
* JOptionPane
* Programación Orientada a Objetos

---

## Autor

**Ignacio Carvacho Faundez**


