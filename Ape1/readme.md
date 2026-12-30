# APE 01: Análisis colaborativo de arquitecturas distribuidas

Práctica 1 de Sistemas Distribuidos. Práctica de análisis, sin código: el grupo investigó y comparó las cuatro arquitecturas principales de un sistema distribuido y seleccionó una para su caso de estudio.

- **Reporte:** [Ape_01.pdf](Ape_01.pdf)
- **Integrantes:** Cristian Tomala, Cristian Valverde, Juan Veintimmilla

## Qué se hizo

| Fase | Actividad |
|---|---|
| 1. Investigación | Se dividieron los temas de forma aleatoria, se consultaron papers y sitios web para completar la matriz de análisis y se elaboró el diagrama en draw.io. |
| 2. Socialización | Cada equipo expuso su arquitectura durante 5 minutos y se completó una matriz comparativa grupal con los aportes de seis grupos. |
| 3. Reporte y entrega | Se respondieron las preguntas de control, se redactaron las conclusiones de manera independiente y se revisó el documento final. |

## Arquitecturas comparadas

| Arquitectura | Estructura | Ventaja principal | Desventaja principal | Ejemplo |
|---|---|---|---|---|
| Cliente-servidor | Arquitectura centralizada donde los clientes envían solicitudes y el servidor administra los recursos y servicios | Facilita el control de usuarios, la seguridad y el mantenimiento centralizado | Si la cantidad de clientes supera la capacidad del servidor, falla y se afecta la disponibilidad | Banco de Loja |
| Peer-to-peer | Red descentralizada en la que cada nodo actúa como cliente y servidor a la vez | Alta escalabilidad, flexibilidad en el reparto de tareas y mínimo impacto si falla un nodo | Administración compleja, rendimiento variable y dificultad para mantener la consistencia de los datos | BitTorrent, Tauri WoW |
| Multicapa | División en capas (presentación, aplicación y datos) que separan responsabilidades e interactúan con la capa inferior | Clara separación de responsabilidades, fácil de manejar y adaptable a entornos en la nube | Genera latencia y complejidad adicional; impide implementaciones independientes al comportarse de forma monolítica | Sistema de Ventas Online |
| Microservicios | Colección de servicios pequeños y autónomos enfocados en una funcionalidad de negocio específica | Implementación ágil, libertad para combinar tecnologías y aislamiento de fallos | Mayor complejidad arquitectónica, congestión por múltiples servicios y menor facilidad en el control de versiones | Amazon |

## Caso de estudio

Para el caso de estudio se eligió la **arquitectura de microservicios**, tomando como criterio principal la proyección y evolución futura del software:

- Permite separar responsabilidades de forma clara en servicios pequeños y autónomos.
- Aporta flexibilidad y escalabilidad independiente para adaptarse a futuras demandas del sistema.
- Facilita el aislamiento de fallos sin comprometer el funcionamiento general de la aplicación.