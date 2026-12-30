import time
from pathlib import Path

# Carpeta compartida fuera de los proyectos servidor y cliente
CARPETA_CANAL = Path(__file__).resolve().parent.parent / "canal"
ARCHIVO_ENTRADA = CARPETA_CANAL / "entrada_servidor.txt"
ARCHIVO_SALIDA = CARPETA_CANAL / "salida_servidor.txt"


def contar_lineas(archivo: Path) -> int:
    if not archivo.exists():
        return 0
    with open(archivo, "r", encoding="utf-8") as f:
        return len(f.readlines())


def ejecutar_cliente():
    CARPETA_CANAL.mkdir(parents=True, exist_ok=True)
    ARCHIVO_ENTRADA.touch(exist_ok=True)
    ARCHIVO_SALIDA.touch(exist_ok=True)

    print("=== CLIENTE INICIADO ===")
    print("Escribe un mensaje para enviar al servidor (o 'salir' para terminar).\n")

    while True:
        mensaje = input("Mensaje > ").strip()

        if mensaje.lower() == "salir":
            print("Cliente cerrado.")
            break

        if not mensaje:
            print("El mensaje no puede estar vacío.\n")
            continue

        # Guardar cantidad actual de respuestas para detectar la nueva
        respuestas_previas = contar_lineas(ARCHIVO_SALIDA)

        # Enviar mensaje al archivo de entrada
        with open(ARCHIVO_ENTRADA, "a", encoding="utf-8") as f_in:
            f_in.write(mensaje + "\n")

        print("Mensaje enviado. Esperando respuesta...")
        time.sleep(2)  # Simulación de latencia

        # Leer respuesta del archivo de salida
        if ARCHIVO_SALIDA.exists():
            with open(ARCHIVO_SALIDA, "r", encoding="utf-8") as f_out:
                respuestas = f_out.readlines()

            if len(respuestas) > respuestas_previas:
                print(f"Respuesta del servidor: {respuestas[-1].strip()}\n")
            else:
                print("No se recibió respuesta. Verifica si el servidor está activo.\n")
        else:
            print("No se encontró el archivo de salida.\n")


if __name__ == "__main__":
    ejecutar_cliente()