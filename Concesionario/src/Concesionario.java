import java.util.concurrent.Semaphore;

public class Concesionario {
private final String[] coches = {
        "Coche 1", "Coche 2", "Coche 3", "Coche 4"
};
private final boolean[] cochesOcupados = new boolean[4];

public synchronized String ocuparCoche(){
    for (int i = 0; i < coches.length; i++) {
        if (!cochesOcupados[i]){
            cochesOcupados[i] = true;
            return coches[i];
        }
    }
    return null;
}

public synchronized void liberarCoche(String coche){
    for (int i = 0; i < coches.length; i++) {
        if (coches[i].equals(coche)){
            cochesOcupados[i] = false;
            return;
        }
    }
}
    public static void main(String[] args) {
    Concesionario concesionario = new Concesionario();
        Semaphore semaforo = new Semaphore(4);

        Cliente[] clientes = new Cliente[9];

        for (int i = 0; i < clientes.length; i++) {
            clientes[i] = new Cliente("Cliente " + (i + 1), semaforo, concesionario);
        }

        for (Cliente value : clientes) {
            value.start();
        }
        for (Cliente cliente : clientes) {
            try {
                cliente.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println("El programa principal ha sido interrumpido.");
                return;
            }
        }
        System.out.println("Todos los clientes han terminado de probar los coches.");
    }


}
