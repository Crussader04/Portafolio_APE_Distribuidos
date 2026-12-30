import java.util.List;

public class Proceso {
    private int id;
    private boolean activo;
    private int coordinadorActual;

    public Proceso(int id, int coordinadorInicial) {
        this.id = id;
        this.activo = true;
        this.coordinadorActual = coordinadorInicial;
    }

    public int getId() { return id; }
    public boolean isActivo() { return activo; }
    public void setActivo(boolean activo) { this.activo = activo; }
    public int getCoordinadorActual() { return coordinadorActual; }
    public void setCoordinadorActual(int coordinadorActual) { this.coordinadorActual = coordinadorActual; }

    // Función para enviar mensajes y contabilizarlos en la simulación
    public boolean enviarMensaje(Proceso destino, String tipoMensaje, SimuladorBully simulador) {
        if (!this.activo) return false;

        simulador.registrarMensaje("P" + this.id + " -> P" + destino.getId() + " : [" + tipoMensaje + "]");

        if (!destino.isActivo()) {
            simulador.registrarEvento("   (Sin respuesta de P" + destino.getId() + " - Proceso inactivo)");
            return false;
        }

        if (tipoMensaje.equals("ELECTION")) {
            // Si el destino está activo y tiene mayor ID, responde OK
            simulador.registrarMensaje("P" + destino.getId() + " -> P" + this.id + " : [OK]");
            return true;
        } else if (tipoMensaje.equals("COORDINATOR")) {
            destino.setCoordinadorActual(this.id);
            return true;
        }
        return false;
    }

    // Procedimiento de elección del Algoritmo Bully
    public void iniciarEleccion(List<Proceso> procesos, SimuladorBully simulador) {
        if (!this.activo) return;

        simulador.registrarEvento("\n--- P" + this.id + " inicia proceso de ELECCIÓN ---");
        boolean recibioOk = false;

        // Enviar ELECTION a todos los procesos con ID superior
        for (Proceso p : procesos) {
            if (p.getId() > this.id) {
                boolean respondio = this.enviarMensaje(p, "ELECTION", simulador);
                if (respondio) {
                    recibioOk = true;
                }
            }
        }

        // Si nadie con ID superior respondió OK, este proceso gana y se proclama coordinador
        if (!recibioOk) {
            simulador.registrarEvento("\n>>> P" + this.id + " no recibió respuestas OK. Se proclama NUEVO COORDINADOR <<<");
            this.coordinadorActual = this.id;
            for (Proceso p : procesos) {
                if (p.getId() != this.id && p.isActivo()) {
                    this.enviarMensaje(p, "COORDINATOR", simulador);
                }
            }
            simulador.setNuevoCoordinador(this.id);
        } else {
            // Los procesos activos con ID superior continúan la elección (en orden ascendente)
            for (Proceso p : procesos) {
                if (p.getId() > this.id && p.isActivo()) {
                    p.iniciarEleccion(procesos, simulador);
                    break; // Evita duplicar cascadas ya resueltas por el siguiente nodo activo
                }
            }
        }
    }
}