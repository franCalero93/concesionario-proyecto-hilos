import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Semaphore;

public class Concesionario {
    public static void main(String[] args) {

        //Clase Semaphore con 4 vechiulos disponibles. Si llega un quinto, tiene que esperar a que haya coches libres.

        Semaphore semaforo = new Semaphore(4);

        //Creamos 4 vehiculos con un arrayList

        List<Vehiculo> coches = new ArrayList<>();
        coches.add(new Vehiculo(1));
        coches.add(new Vehiculo(2));
        coches.add(new Vehiculo(3));
        coches.add(new Vehiculo(4));

        //Tambien se puede crear con un bucle for
//        for(int i=1; i<= 4; i++){
//            coches.add(new Vehiculo(i));
//        }

        //Creamos 9 clientes y almacenamos en un array de tipo Cliente.

        Cliente[] clientes = new Cliente[9];

        for(int i= 0; i < 9; i++){
            clientes[i] = new Cliente("Cliente: " + (i+1) ,semaforo, coches);
            //cada cliente tiene su nombre, un semaforo compartido y la misma lista de coches.
        }

        //Iniciamos todos los hilos: para cada cliente c dentro del array clientes, ejecutamos el hilo con start.

        for(Cliente c: clientes){
            c.start();

            try {
                Thread.sleep(1000 + (int)(Math.random()* 2000));
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
