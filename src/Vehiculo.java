public class Vehiculo {
    //Creamos las variables y el constructor 
    protected String marca, modelo;
    protected int anio;

    public Vehiculo(String marca, String modelo, int anio) {
        this.marca = marca;
        this.modelo = modelo;
        this.anio = anio;
    }
    //Creamos los metodos que nos piden
    public void mostrarInformacion(){
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Anio: " + anio);
    }

    public final String descripcionCorta(){
        return marca + " " + modelo;
    }
}
