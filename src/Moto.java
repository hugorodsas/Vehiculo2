//Creamos la clase Moto que extiende de Vehiculo
public class Moto extends Vehiculo{
    //Creamos las variable y el constructor
    private int cilindrada;

    public Moto(String marca, String modelo, int anio, int cilindrada) {
        super(marca, modelo, anio);
        this.cilindrada = cilindrada;
    }
    //Creamos el metodo mostrarInformacion
    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Cilindrada: " + cilindrada);
    }
}
