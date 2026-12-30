import time
from pathlib import Path

# Carpeta compartida fuera de los proyectos servidor y cliente
CARPETA_CANAL = Path(__file__).resolve().parent.parent / "canal"
ARCHIVO_ENTRADA = CARPETA_CANAL / "entrada_servidor.txt"
ARCHIVO_SALIDA = CARPETA_CANAL / "salida_servidor.txt"


def inicializar_canal():
    """Crea la carpeta compartida y los archivos de comunicación si no existen."""
    CARPETA_CANAL.mkdir(parents=True, exist_ok=True)
    ARCHIVO_ENTRADA.touch(exist_ok=True)
    ARCHIVO_SALIDA.touch(exist_ok=True)


def procesar_mensaje(mensaje: str) -> str:
    """Convierte el mensaje a mayúsculas y lo invierte."""
    en_mayusculas = mensaje.upper()
    invertido = en_mayusculas[::-1]
    return f"MAYÚSCULAS: {en_mayusculas} | INVERTIDO: {invertido}"


def ejecutar_servidor():
    inicializar_canal()
    print("=== SERVIDOR INICIADO ===")
    print(f"Escuchando en: {ARCHIVO_ENTRADA}")
    print("Presiona Ctrl+C para detener el servidor.\n")

    # Control de líneas ya procesadas para evitar reprocesar mensajes
    with open(ARCHIVO_ENTRADA, "r", encoding="utf-8") as f:
        lineas_procesadas = len(f.readlines())

    try:
        while True:
            if ARCHIVO_ENTRADA.exists():
                with open(ARCHIVO_ENTRADA, "r", encoding="utf-8") as f:
                    lineas = f.readlines()

                # Si el archivo se vació manualmente, reiniciar el puntero
                if len(lineas) < lineas_procesadas:
                    lineas_procesadas = len(lineas)

                # Detectar contenido nuevo
                if len(lineas) > lineas_procesadas:
                    nuevas_lineas = lineas[lineas_procesadas:]

                    for linea in nuevas_lineas:
                        mensaje = linea.strip()
                        if not mensaje:  # Manejo de líneas/archivos vacíos
                            continue

                        print(f"[Recibido]: {mensaje}")
                        resultado = procesar_mensaje(mensaje)

                        with open(ARCHIVO_SALIDA, "a", encoding="utf-8") as f_out:
                            f_out.write(resultado + "\n")

                        print(f"[Respondido]: {resultado}\n")

                    lineas_procesadas = len(lineas)

            # Revisión periódica
            time.sleep(0.5)

    except KeyboardInterrupt:
        print("\nServidor detenido por el usuario.")


if __name__ == "__main__":
    ejecutar_servidor()