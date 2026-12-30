# APE 10: Algoritmo de elección de coordinador (Bully Algorithm)

Práctica 10 de Sistemas Distribuidos. Implementación y simulación en Java (entorno dockerizado) del **Algoritmo Bully** para la elección dinámica de un coordinador tras la falla del líder, analizando el intercambio de mensajes (`ELECTION`, `OK`, `COORDINATOR`), el tiempo de convergencia y su escalabilidad.

* **Reporte:** [Ape10.pdf](Ape10.pdf)

* **Integrante:** Cristian A. Tomala G.

## Estructura del proyecto

```
Practica_Bully/
├── Dockerfile
├── Main.java
└── Proceso.java

```

## Cómo ejecutarlo

Desarrollado con **Java (OpenJDK 25)** y **Docker**.

### Ejecución local con Java

```
cd Practica_Bully
javac Proceso.java Main.java
java Main

```

### Ejecución con Docker

```
cd Practica_Bully
docker build -t practica-bully .
docker run --rm practica-bully

```

## Qué se hizo

| Parte | Actividad | 
| ----- | ----- | 
| 1\. Preparación del entorno | Se verificó la instalación de Java (`OpenJDK 25.0.4.1`) y Docker (`29.7.2`), creando la carpeta `Practica_Bully` y la estructura base de clases. | 
| 2\. Implementación básica | Se implementó la clase `Proceso` (ID único, estado activo/inactivo y envío de mensajes) y `SimuladorBully` en `Main.java` con cinco procesos ($P_1$ a $P_5$) y $P_5$ como coordinador inicial. | 
| 3\. Simulación de falla | Se desactivó $P_5$ y se hizo que $P_2$ detectara la falla, registrando los 12 mensajes intercambiados (`ELECTION`, `OK`, `COORDINATOR`) hasta proclamar a $P_4$ como nuevo coordinador. | 
| 4\. Análisis de escalabilidad | Se midió la cantidad de mensajes y el tiempo de convergencia al escalar el sistema a $5$, $10$, $20$ y $50$ procesos. | 

## Resultados de escalabilidad

| Nro. de procesos ($N$) | Nuevo coordinador | Total de mensajes | Tiempo de convergencia (ms) | 
| ----- | ----- | ----- | ----- | 
| 5 | `P4` | 12 | `0.4172` | 
| 10 | `P9` | 72 | `2.6769` | 
| 20 | `P19` | 342 | `2.8285` | 
| 50 | `P49` | 2352 | `13.6224` | 

## Conceptos demostrados

* **Mensajes del protocolo:** `ELECTION` (inicia elección hacia IDs superiores), `OK` (un nodo superior toma el relevo) y `COORDINATOR` (el nodo activo con mayor ID anuncia su liderazgo).

* **Complejidad de mensajes:** En el peor caso (cuando un nodo de ID bajo detecta la falla), el tráfico crece de forma cuadrática ($O(N^2)$), pasando de 12 mensajes con 5 nodos a 2352 con 50 nodos.

* **Ventaja y limitación:** Garantiza determinismo y convergencia hacia un único líder sin ambigüedades, pero genera una sobrecarga elevada de red en sistemas con muchos nodos.