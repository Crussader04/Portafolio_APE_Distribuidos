# APE 02: Arquitectura de Sistemas Distribuidos (comunicación cliente-servidor con archivos)

Práctica 2 de Sistemas Distribuidos. Desarrollo independiente de dos componentes desacoplados (cliente y servidor) que se comunican de forma indirecta a través de archivos de texto ubicados en una carpeta compartida.

- **Reporte:** [APE02.pdf](APE02.pdf)
- **Integrantes:** Cristian Tomala

## Estructura del proyecto

```text
ape02_distribuidos/
├── canal/
│   ├── entrada_servidor.txt
│   └── salida_servidor.txt
├── servidor/
│   └── servidor.py
└── cliente/
    └── cliente.py
```

## Qué se hizo

| Parte | Actividad |
|---|---|
| 1. Desarrollo del servidor | Se implementó `servidor.py` como un servicio continuo que monitorea `entrada_servidor.txt`, procesa únicamente los mensajes nuevos (conversión a mayúsculas e inversión de texto), maneja líneas vacías y escribe el resultado en `salida_servidor.txt`. |
| 2. Desarrollo del cliente | Se implementó `cliente.py` de forma independiente, sin conocer la lógica interna del servidor. Solicita mensajes al usuario, los escribe en `entrada_servidor.txt`, simula latencia y lee la respuesta desde `salida_servidor.txt`. |
| 3. Integración y pruebas | Se ejecutaron ambos módulos por separado, enviando múltiples mensajes para verificar el flujo de comunicación, el desacoplamiento y el registro progresivo en los archivos del canal. |

## Cómo ejecutarlo

1. Inicia primero el servidor en una terminal:
   ```bash
   python servidor/servidor.py
   ```
2. En otra terminal, ejecuta el cliente:
   ```bash
   python cliente/cliente.py
   ```
3. Escribe mensajes en la consola del cliente y verifica cómo se registran las peticiones en `canal/entrada_servidor.txt` y las respuestas procesadas en `canal/salida_servidor.txt`.

## Conceptos demostrados

- **Desacoplamiento:** El cliente y el servidor no dependen del código interno del otro; solo comparten el formato y la ubicación de los archivos de comunicación.
- **Comunicación indirecta:** El intercambio de información ocurre mediante un medio compartido (`canal/`) en lugar de una conexión directa.
- **Limitaciones del modelo:** Se evidencian restricciones como la falta de tiempo real, la dependencia del sistema de archivos local y posibles conflictos de escritura si varios clientes operan simultáneamente.