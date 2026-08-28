package dev.rampmaster;

/**
 * De acuerdo a los supuestos, el vehiculo no es materializable o
 * puede crear un objeto directo, por lo tanto es abstracto
 */
public abstract class Vehiculo {

    // Atributos
    protected String marca;
    protected String modelo;
    protected int velocidadMaxima;

    // Constructor
    public Vehiculo(
            String marca,
            String modelo,
            int velocidadMaxima
    ){
        this.marca = marca;
        this.modelo = modelo;
        this.velocidadMaxima = velocidadMaxima;
    }

    // Getters y Setters
    public String getMarca(){
        return this.marca;
    }

    public void setMarca(String marca){
        this.marca = marca;
    }

    public String getModelo(){
        return this.modelo;
    }

    public void setModelo(String modelo){
        this.modelo = modelo;
    }

    public int getVelocidadMaxima(){
        return this.velocidadMaxima;
    }

    public void setVelocidadMaxima(int velocidadMaxima){
        this.velocidadMaxima = velocidadMaxima;
    }

    // Comportamiento
    public abstract void desplazamiento();
}
