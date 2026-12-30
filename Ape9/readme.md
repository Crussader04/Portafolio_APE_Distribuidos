# APE 09: Implementación de algoritmos de exclusión mutua

Práctica 9 de Sistemas Distribuidos. Implementación y análisis en Python (`multiprocessing` y `Queue`) de tres algoritmos clásicos de exclusión mutua distribuida: Servidor Centralizado, Ricart-Agrawala y Anillo de Token, evaluando su complejidad de mensajes, puntos únicos de falla y comportamiento frente a la inanición.

* **Reporte:** [Ape9.pdf](Ape9.pdf)
* **Integrante:** Cristian Abraham Tomala Gonzalez

## Estructura del proyecto

```text
lab_mutual_exclusion/
└── algoritmos_exclusion.py
```

## Cómo ejecutarlo

Requiere Python 3.8 o superior (probado en Linux con Python 3.14.7, utilizando únicamente librerías estándar: `multiprocessing`, `queue`, `time` y `random`).

```bash
cd lab_mutual_exclusion
python3 algoritmos_exclusion.py
```

Al iniciar, el menú interactivo permite elegir el algoritmo a simular con $N = 3$ nodos:

1. Servidor Centralizado
2. Ricart y Agrawala
3. Anillo de Token

## Algoritmos comparados

| Algoritmo | Coordinación | Mensajes por entrada a la SC | Inanición observada | Punto único de falla (SPOF) |
| --- | --- | --- | --- | --- |
| **Servidor Centralizado** | Un proceso coordinador atiende peticiones en orden FIFO (`REQUEST`, `GRANT`, `RELEASE`) | $O(1)$: 3 mensajes fijos | No (atención FIFO en `Queue`) | Sí, el servidor coordinador; si cae, ningún nodo vuelve a entrar a la SC |
| **Ricart y Agrawala** | Nodos P2P con reloj lógico de Lamport y desempate por `node_id`; esperan $N - 1$ respuestas `REPLY` | $O(N)$: $2(N - 1)$ mensajes (4 para $N = 3$) | No (el orden total por timestamp lógico garantiza equidad) | Sin servidor central, pero si cualquier nodo cae y no responde `REPLY`, el sistema se bloquea |
| **Anillo de Token** | Paso cíclico del mensaje `"TOKEN"` ($0 \rightarrow 1 \rightarrow 2 \rightarrow 0$) | Entre $1$ y $N - 1$ saltos (1 a 2 para $N = 3$) | No (el token rota obligatoriamente tras salir de la SC) | Sí, la pérdida del token o la caída de cualquier nodo rompe el anillo y detiene el sistema |

## Experimento de inanición

Para comprobar la justicia del **Anillo de Token**, se modificó la función `token_ring_node` en el Nodo 0:

* Se forzó `want_cs = True` en todas sus iteraciones y se redujo su espera fuera de la sección crítica a `time.sleep(0.05)`, mientras los nodos 1 y 2 mantuvieron su espera normal (`0.5` a `1.5 s`).
* **Resultado:** No se produjo inanición en los nodos 1 y 2. Al salir de la SC, el Nodo 0 está obligado a ceder el token al siguiente nodo (`(node_id + 1) % num_nodes`) y esperar una vuelta completa para volver a entrar, garantizando acceso equitativo.