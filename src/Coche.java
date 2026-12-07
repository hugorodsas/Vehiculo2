//Creamos la clase Coche, el cual extiende de la clase Vehiculo
public class Coche extends Vehiculo{
    //Creamos la variable y el constructor
    private int numPuertas;

    public Coche(String marca, String modelo, int anio, int numPuertas) {
        super(marca, modelo, anio);
        this.numPuertas = numPuertas;
    }
    //Creamos los metodos que nos piden
    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Numero de puertas: " + numPuertas);
    }

    /*@Override
    public String descripcioncorta(){
        return "Coche: " + marca + " " + modelo;
    }*/
}
