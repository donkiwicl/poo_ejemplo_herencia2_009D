package dev.rampmaster;

public class TrenPequeno extends Vehiculo implements Arrendable {
    //atributos
    private int vagones;

    //Constructor
    public TrenPequeno(
            String marca,
            String modelo,
            int velocidadMaxima,
            int vagones
    ){
        super(marca, modelo, velocidadMaxima);
        this.vagones = vagones;
    }

    // Getters y Setters
    public int getVagones(){
        return this.vagones;
    }

    public void setVagones(int vagones){
        this.vagones = vagones;
    }

    // Comportamiento
    @Override
    public void desplazamiento(){
        System.out.println("Desplazando");
    }

    @Override
    public void arrendar(){
        System.out.println("Tren Arrendado");
    }

    @Override
    public void devolver(){
        System.out.println("Tren devuelto");
    }
}
