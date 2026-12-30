# APE 11: Tolerancia a Fallas Bizantinas (Byzantine Fault Tolerance - BFT)

Práctica 11 de Sistemas Distribuidos. Implementación sobre un clúster de 4 microservicios en Java (integrando el Algoritmo Bully de la Práctica 10) de un mecanismo de votación y consenso tolerante a fallas bizantinas ($N \ge 3f + 1$), incluyendo la detección de mensajes contradictorios y la generación de gráficos comparativos con **JFreeChart**.

* **Reporte:** [Ape_11.pdf](Ape_11.pdf)
* **Repositorio:** <https://github.com/Crussader04/APE_Nro_11.git>
* **Integrante:** Cristian A. Tomala G.

## Estructura del proyecto

```
ms-consenso-bft/
├── graficos/
│   └── evaluacion_tolerancia_bft.png
├── src/main/java/ec/edu/unl/lms/consenso/
│   └── MsConsensoBftApplication.java
├── Dockerfile
└── pom.xml
```

## Clúster de microservicios ($N = 4$)

| Nodo | Microservicio | Puerto | Rol |
| --- | --- | --- | --- |
| `Nodo-1` | `ms-usuarios` | `8091` | Participante / Bizantino en pruebas ($f = 1, 2$) |
| `Nodo-2` | `ms-cursos` | `8092` | Participante / Bizantino en pruebas ($f = 2$) |
| `Nodo-3` | `ms-evaluaciones` | `8093` | Participante honesto |
| `Nodo-4` | `ms-certificados` | `8094` | Coordinador activo (elegido vía Bully) |

## Endpoints y pruebas principales

1. **Elección de coordinador (Bully) y verificación de estado:**
   ```bash
   curl -X POST http://localhost:8091/api/cluster/eleccion
   curl -s http://localhost:8094/api/cluster/estado
   ```

2. **Ronda de consenso sin fallas ($f = 0$):**
   ```bash
   curl -X POST "http://localhost:8094/api/consenso/ronda?decision=Aprobar+Transaccion&votoHonesto=SI"
   ```

3. **Simulación de nodos bizantinos ($f = 2$):**
   ```bash
   curl -X POST "http://localhost:8091/api/cluster/bizantino?activo=true"
   curl -X POST "http://localhost:8092/api/cluster/bizantino?activo=true"
   curl -X POST "http://localhost:8094/api/consenso/ronda?decision=Aprobar+Transaccion&votoHonesto=SI"
   ```

4. **Evaluación automática y generación de gráfico (`JFreeChart`):**
   ```bash
   curl -X POST http://localhost:8094/api/consenso/evaluar-tolerancia
   # Visualizar PNG generado:
   curl -s http://localhost:8094/api/consenso/grafico --output evaluacion_tolerancia_bft.png
   ```

## Resultados comparativos ($N = 4$ nodos)

Condición teórica evaluada: $N \ge 3f + 1$

| Escenario ($f$) | Nodos honestos | Nodos bizantinos activos | Mínimo requerido ($3f + 1$) | ¿Cumple $N \ge 3f + 1$? | Inconsistencias y resultado |
| --- | --- | --- | --- | --- | --- |
| **0 Bizantinos** | 4 | Ninguno | 1 | Sí | `0` inconsistencias. **APROBADA** (4 votos `SI` unánimes). |
| **1 Bizantino** | 3 | `Nodo-1` (`ms-usuarios`) | 4 | Sí | `1` inconsistencia (`Nodo-1` envió `SI` y `NO`). **APROBADA**; la mayoría honesta neutralizó la falla. |
| **2 Bizantinos** | 2 | `Nodo-1` (`ms-usuarios`), `Nodo-2` (`ms-cursos`) | 7 | No | `2` inconsistencias (mensajes divergentes). **CONSENSO COMPROMETIDO / INVÁLIDO** ($N < 7$). |

## Conceptos demostrados

* **Rol del coordinador (Bully):** `Nodo-4` orquesta las rondas de votación, recopila los votos cruzados y consolida las inconsistencias detectadas.
* **Límite de tolerancia BFT:** Con $N = 4$ nodos el sistema tolera como máximo $f = 1$ nodo bizantino; al introducir $f = 2$ se pierde la garantía de seguridad (se requerirían al menos 7 nodos).
* **Detección de divergencias:** El registro cruzado de votos permite identificar en tiempo real qué nodos enviaron mensajes contradictorios (`SI` y `NO`).