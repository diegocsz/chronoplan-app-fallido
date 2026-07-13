# ChronoPlan - Motor de Optimización de Horarios

Este proyecto contiene el backend del sistema **ChronoPlan**, desarrollado como parte del proyecto final del curso de *Algoritmos y Estructura de Datos*. El sistema implementa un motor de optimización para la generación automática de horarios académicos, utilizando técnicas de backtracking y estructuras de datos para resolver conflictos de disponibilidad de manera eficiente.

## 1. Tecnologías Utilizadas

* **Java 25**: Lenguaje base del proyecto.
* **Spring Boot**: Framework utilizado para la capa de servicios REST.
* *Configuración inicial generada mediante [Spring Initializr*](https://start.spring.io/).


* **Maven**: Gestor de dependencias y ciclo de vida del proyecto.

## 2. Requisitos Previos (Entorno Arch Linux / Manjaro)

El proyecto requiere las herramientas estándar de desarrollo Java. Puedes instalarlas mediante `pacman`:

```bash
# Instalación del JDK 25
sudo pacman -S jdk-openjdk

# Instalación de Maven
sudo pacman -S maven

```

## 3. Ejecución del Proyecto

1. **Clonar el repositorio:**
```bash
git clone <url-del-repositorio>
cd ChronoPlan-Backend

```


2. **Compilar el proyecto:**
Para limpiar y empaquetar el proyecto, ejecuta:
```bash
mvn clean install

```


3. **Ejecutar el servidor:**
Para iniciar el motor y habilitar el endpoint de optimización:
```bash
mvn spring-boot:run

```



## 4. Especificaciones Técnicas

El núcleo del sistema optimiza el proceso de **Backtracking** mediante el uso eficiente de las siguientes estructuras de datos (detalladas en el informe `FinalAlgoritmos.pdf`):

* **Tablas de dispersión (HashMap)**: Para un acceso O(1) a la información de secciones.
* **TreeMap**: Para el ordenamiento jerárquico de las franjas horarias.
* **Listas enlazadas (LinkedList)**: Para la gestión dinámica de datos.
* **Cola de prioridad (PriorityQueue)**: Para la selección prioritaria de las mejores combinaciones según su puntaje.

## 5. API Endpoint

El sistema expone el siguiente endpoint para el motor de backtracking:

* **URL**: `http://localhost:8080/api/generar`
* **Método**: `POST`
* **Descripción**: Recibe la estructura de cursos (JSON) y devuelve las combinaciones óptimas ordenadas por su puntaje de optimización.

---

*Intento fallido de Diego XD.*