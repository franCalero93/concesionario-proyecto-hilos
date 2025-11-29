/**
 * @autor fcr19
 */


/*
Clase Vehiculo que sirve para luego crear coches
Tendrá 2 atributos y 2 métodos para liberar y ocupar
 */
public class Vehiculo {
    private int id;
    private boolean estaOcupado;

    //constructor

    public Vehiculo(int id){
        this.id = id;
        this.estaOcupado = false; //significa que está libre
    }


    public int getId() {
        return id;
    }

    public boolean estaOcupado() {
        return estaOcupado;
    }

    //metodos para cambiar el estado del coche

    public void ocupar(){
        estaOcupado = true;
    }

    public void liberar(){
        estaOcupado = false;
    }
}
