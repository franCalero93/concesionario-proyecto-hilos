import java.util.List;
import java.util.concurrent.Semaphore;

/**
 * @autor fcr19
 */

/*
La clase Cliente la de los hilos, por lo que extenderá de Thread
Run es la base donde podremos ejecutar los hilos mediante start().
 */

public class Cliente extends Thread {
    private String nombre; //para identificar a cada cliente (9)
    private Semaphore semaforo;
    private List<Vehiculo> coches;

    public Cliente(String nombre, Semaphore semaforo, List<Vehiculo> coches) {
        this.nombre = nombre;
        this.semaforo = semaforo;
        this.coches = coches;
    }

    @Override
    public void run() { //method que se ejecuta cuando hagamos start()
        try {
            semaforo.acquire(); //el semaforo se bloquea cuando hay 4 coches probandose.

            Vehiculo coche = elegirCocheLibre();

            if (coche != null) { //esto significa que, si no encuentra ninguno (null) no devuelve nada. Pero como es !null, es lo contrario. Si devuelve un coche libre, entramos en el if.
                System.out.println(nombre + "...probando coche: " + coche.getId());


                Thread.sleep(1000 + (int) (Math.random() * 4000)); //simula la vida real, ya que no siempre va a tardar lo mismo un cliente. Uno lo prueba 1 segundo, el otro 4....

                System.out.println(nombre + "... terminó de probar el coche..." + coche.getId());

                synchronized (coches) {
                    coche.liberar();
                }

            }

            semaforo.release(); //libera para que otro cliente pueda usarlo
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    //Creamos este método para elegir un coche si está libre

    private Vehiculo elegirCocheLibre() {
        synchronized (coches) { //esto evita que un coche se pruebe por 2 clientes a la vez
            for (Vehiculo v : coches) {
                if (!v.estaOcupado()) {
                    v.ocupar();
                    return v;
                }
            }
        }
        return null; //es que no hay ningun coche libre.
    }
}

