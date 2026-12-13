import java.util.concurrent.Semaphore;

public class Cliente extends Thread {

    private final String nombre;
    private final Concesionario concesionario;
    private final Semaphore semaforo;
    //Constructor
    public Cliente(String nombre, Semaphore semaforo, Concesionario concesionario){
        this.nombre = nombre;
        this.semaforo = semaforo;
        this.concesionario = concesionario;
    }

    @Override
    public void run(){
        boolean permisoAdquirido = false;
        String coche = null;
        try {
            semaforo.acquire();
            permisoAdquirido = true;
            coche = concesionario.ocuparCoche();
            System.out.println(nombre + " probando vehículo " + coche);
            Thread.sleep(5000);
            System.out.println(nombre + " terminó de probar el vehículo " + coche);

        }catch (InterruptedException e){
            System.out.println(nombre + " ha sido interrumpido.");
            Thread.currentThread().interrupt();
        }finally {
            if (coche != null){
                concesionario.liberarCoche(coche);
            }

            if (permisoAdquirido){
                semaforo.release();
            }
        }

    }




}
