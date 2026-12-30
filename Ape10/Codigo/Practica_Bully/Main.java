import java.util.ArrayList;
import java.util.List;

class SimuladorBully {
    private int totalMensajes = 0;
    private int nuevoCoordinador = -1;
    private boolean imprimirLogs;

    public SimuladorBully(boolean imprimirLogs) {
        this.imprimirLogs = imprimirLogs;
    }

    public void registrarMensaje(String detalle) {
        totalMensajes++;
        if (imprimirLogs) {
            System.out.println("  [Msg #" + totalMensajes + "] " + detalle);
        }
    }

    public void registrarEvento(String evento) {
        if (imprimirLogs) {
            System.out.println(evento);
        }
    }

    public int getTotalMensajes() { 
        return totalMensajes; }
    public int getNuevoCoordinador() { 
        return nuevoCoordinador; }
    public void setNuevoCoordinador(int id) { 
        this.nuevoCoordinador = id; }
}

public class Main {
    public static void main(String[] args) {
        System.out.println(" SIMULACIÓN ALGORITMO BULLY (N = 5)");
        ejecutarSimulacion(5, 2, true);

        System.out.println(" COMPARACIÓN CON DIFERENTES NODOS");
        System.out.printf("%-15s | %-18s | %-18s | %-15s%n", "Nro. Procesos", "Nuevo Coordinador", "Total Mensajes", "Tiempo (ms)");
        System.out.println("-------------------------------------------------------------------------");
        
        int[] tamanos = {5, 10, 20, 50};
        for (int n : tamanos) {
            ejecutarSimulacion(n, 2, false);
        }
    }

    public static void ejecutarSimulacion(int numProcesos, int idDetector, boolean mostrarDetalle) {
        List<Proceso> procesos = new ArrayList<>();
        int coordinadorInicial = numProcesos; // El de mayor ID (ej. P5)

        // Parte 2: Crear lista de procesos y asignar coordinador inicial
        for (int i = 1; i <= numProcesos; i++) {
            procesos.add(new Proceso(i, coordinadorInicial));
        }

        if (mostrarDetalle) {
            System.out.println("Procesos creados: P1 a P" + numProcesos + " | Coordinador inicial: P" + coordinadorInicial);
        }

        // Parte 3: Desactivar el coordinador (P5) y hacer que P2 detecte la falla
        Proceso coord = procesos.get(coordinadorInicial - 1);
        coord.setActivo(false);
        if (mostrarDetalle) {
            System.out.println("[FALLA] El coordinador P" + coord.getId() + " ha dejado de responder.");
            System.out.println("[DETECCIÓN] P" + idDetector + " detecta la falla del coordinador.");
        }

        SimuladorBully simulador = new SimuladorBully(mostrarDetalle);

        // Medición de tiempo de convergencia (Parte 4)
        long inicio = System.nanoTime();
        Proceso detector = procesos.get(idDetector - 1);
        detector.iniciarEleccion(procesos, simulador);
        long fin = System.nanoTime();

        double tiempoMs = (fin - inicio) / 1_000_000.0;

        if (mostrarDetalle) {
            System.out.println("\n--- RESUMEN DE LA ELECCIÓN (N = " + numProcesos + ") ---");
            System.out.println("Nuevo Coordinador elegido : P" + simulador.getNuevoCoordinador());
            System.out.println("Cantidad total de mensajes: " + simulador.getTotalMensajes());
            System.out.printf("Tiempo de convergencia    : %.4f ms%n", tiempoMs);
        } else {
            System.out.printf("%-15d | P%-17d | %-18d | %-15.4f%n",
                    numProcesos, simulador.getNuevoCoordinador(), simulador.getTotalMensajes(), tiempoMs);
        }
    }
}