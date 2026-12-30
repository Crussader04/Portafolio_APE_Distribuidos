# APE 07: Análisis comparativo de algoritmos de sincronización

Práctica 7 de Sistemas Distribuidos. Práctica teórica y de análisis, sin código: se investigaron los principales algoritmos y mecanismos de sincronización en sistemas concurrentes y distribuidos para evaluar su eficiencia, escalabilidad y casos de uso.

* **Reporte:** [APE07.pdf](APE07.pdf)
* **Integrante:** Cristian A. Tomala G.

## Qué se hizo

| Parte | Actividad |
| --- | --- |
| 1. Investigación teórica | Se definieron los conceptos clave de concurrencia y sincronización (sección crítica, exclusión mutua, espera activa y deadlock) y se analizaron algoritmos clásicos (Peterson, Dekker), mecanismos modernos (semáforos, mutex, monitores, spinlocks) y algoritmos distribuidos (Lamport, Ricart-Agrawala). |
| 2. Análisis comparativo | Se elaboró una matriz comparativa evaluando procesos soportados, complejidad, consumo de CPU, escalabilidad, facilidad de implementación y aplicaciones prácticas. |
| 3. Interpretación | Se identificó el mecanismo más eficiente para sistemas multicore, sistemas distribuidos y aplicaciones de tiempo real, junto con sus ventajas, desventajas y conclusiones personales. |
| 4. Preguntas de control | Se respondieron las 10 preguntas de control sobre condiciones de carrera, exclusión mutua, interbloqueos y sincronización distribuida. |

## Algoritmos y mecanismos comparados

| Mecanismo | Entorno | Tipo de espera / Red | Ventaja principal | Desventaja principal |
| --- | --- | --- | --- | --- |
| Peterson / Dekker | 2 procesos (memoria compartida) | Espera activa | Solución pura por software sin soporte de SO | Solo soporta 2 procesos y consume CPU al esperar |
| Spinlocks | $N$ hilos (multicore) | Espera activa | Latencia mínima en secciones críticas muy cortas | Desperdicia ciclos de CPU si la espera se prolonga |
| Mutex | $N$ hilos (memoria compartida) | Espera bloqueante | Bajo consumo de CPU y propiedad estricta del bloqueo | Costo de cambio de contexto y riesgo de deadlock |
| Semáforos | $N$ hilos (memoria compartida) | Espera bloqueante | Controla múltiples instancias de un recurso y señalización | Propenso a errores humanos al emparejar `wait`/`signal` |
| Monitores | $N$ hilos (alto nivel) | Espera bloqueante | Encapsula datos y exclusión mutua automáticamente | Menor control de bajo nivel; depende del lenguaje |
| Lamport | $N$ nodos distribuidos | $3(N - 1)$ mensajes | Exclusión mutua y orden total sin coordinador central | Alto tráfico de red y sensible a la caída de nodos |
| Ricart-Agrawala | $N$ nodos distribuidos | $2(N - 1)$ mensajes | Reduce el tráfico de red frente a Lamport al omitir `RELEASE` | Sigue bloqueándose si un nodo falla y no responde |

## Elección por escenario

* **Sistemas multicore:** **Mutex y monitores** para secciones críticas generales (evitan desperdiciar CPU) y **spinlocks** únicamente para bloqueos de muy corta duración en el kernel.
* **Sistemas distribuidos:** **Ricart-Agrawala** frente a Lamport por reducir en un tercio los mensajes en red ($2(N-1)$ vs. $3(N-1)$).
* **Aplicaciones de tiempo real:** **Mutex con herencia o techo de prioridad** para garantizar determinismo y evitar la inversión de prioridad.