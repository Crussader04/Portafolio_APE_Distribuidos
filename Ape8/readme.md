# APE 08: Sincronización de relojes en sistemas distribuidos

Práctica 8 de Sistemas Distribuidos. Implementación en Python 3 (sockets TCP/UDP y serialización JSON) de algoritmos de sincronización de relojes físicos (Cristian y Berkeley) y lógicos (Lamport y Vectores de Tiempo), evaluando el impacto de la latencia de red mediante capturas en Wireshark.

* **Reporte:** [Ape08_CT_Distribuidos.pdf]
* **Repositorio:** [https://github.com/Crussader04/ape08-sincronizacion-relojes.git]
* **Video demostrativo:** [https://youtu.be/GZnb8x-CLi4]
* **Integrante:** Cristian A. Tomala G.

## Entorno de pruebas

En lugar de equipos físicos con switch, la práctica se desplegó sobre dos máquinas virtuales **Ubuntu Server 26.04.1 LTS** en **KVM/QEMU** conectadas a la red NAT virtual `virbr0` (`192.168.122.0/24`), capturando el tráfico desde el host con **Wireshark 4.6.10**.

| Nodo | IP (`enp1s0`) | Roles en la práctica |
|---|---|---|
| `vm1` | `192.168.122.114` | Servidor Cristian (`5001`), Maestro Berkeley (`5002`), PC1 Lamport (`5003`), PC1 y PC3 Vectores (`5004`, `5005`) |
| `vm2` | `192.168.122.151` | Cliente Cristian (`5001`), Esclavo Berkeley (`5002`), PC2 Lamport (`5003`), PC2 Vectores (`5004`) |

## Módulos implementados

| Algoritmo | Archivos | Protocolo / Puerto | Captura Wireshark | Descripción |
|---|---|---|---|---|
| **Cristian** | `cristian/server.py`, `client.py` | TCP y UDP (`5001`) | `cristian_tcp.pcap`, `cristian_udp.pcap` | El cliente (`vm2`, atraso simulado de $-300\text{ s}$) solicita la hora y ajusta su reloj con $\text{RTT} = t_3 - t_1$ y $\text{Delay} = \text{RTT}/2$. |
| **Berkeley** | `berkeley/master.py`, `slave.py` | TCP (`5002`) | `berkeley.pcap` | El maestro (`vm1`, `--offset 60 s`) consulta al esclavo (`vm2`, `--offset 300 s`), compensa con $\text{RTT}/2$, promedia los relojes y envía el ajuste con `ACK`. |
| **Lamport** | `lamport/node.py` | UDP (`5003`) | `lamport.pcap` | Nodos P2P iniciando en $L = 0$ que actualizan su contador lógico mediante $L = \max(L_{\text{local}}, L_{\text{recibido}}) + 1$. |
| **Vectores de Tiempo** | `vectores/node.py` | UDP (`5004`, `5005`) | `vectores.pcap` | Intercambio de vectores de reloj entre PC1, PC2 y PC3 para detectar concurrencia ($A \parallel B$) comparando posiciones (`[0, 1, 0]` vs. `[1, 0, 0]`). |

## Resultados y análisis de latencia

| Algoritmo | Tipo / Arquitectura | RTT observado en Wireshark | Impacto de la latencia |
|---|---|---|---|
| **Cristian** | Físico / Cliente-Servidor | TCP: `0.71` – `1.06 ms` / UDP: `0.65` – `1.36 ms` (prom. `1.00 ms`) | **Directo y crítico:** asume simetría ($\text{Delay} = \text{RTT}/2$); cualquier asimetría o *jitter* introduce error en el ajuste. |
| **Berkeley** | Físico / Maestro-Esclavo | TCP consulta: `42.19 ms` | **Moderado:** el maestro mide el RTT individual y suma $\text{RTT}/2$ antes de promediar, evitando confundir retardo de red con reloj atrasado. |
| **Lamport** | Lógico / Distribuido P2P | N/A (mensajería unidireccional) | **Nulo sobre el orden causal:** preserva $A \rightarrow B \Rightarrow L(A) < L(B)$ sin depender del tiempo físico ni del reordenamiento de paquetes. |
| **Vectores de Tiempo** | Lógico / Distribuido P2P | N/A (mensajería unidireccional) | **Nulo sobre la causalidad:** identifica con precisión eventos concurrentes ($A \parallel B$) sin importar el orden físico de llegada en Wireshark. |

## Conclusiones clave

* Los algoritmos de relojes físicos (**Cristian** y **Berkeley**) dependen directamente del RTT y de la simetría de la red.
* En tráfico de red para $N$ nodos, **Berkeley** genera más mensajes por ciclo ($3(N-1)$ o $4(N-1)$ con `ACK`) frente a **Cristian** ($2(N-1)$).
* Los relojes lógicos desacoplan el ordenamiento de eventos de la latencia física, y los **Vectores de Tiempo** superan a **Lamport** al permitir detectar concurrencia de forma exacta.