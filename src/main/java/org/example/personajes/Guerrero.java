package org.example.personajes;

public class Guerrero extends Personaje{
    private int fuerza;

    public Guerrero(String nombre, int nivel, int fuerza){
        super(nombre, nivel,150);
        if(fuerza < 0){
            throw new IllegalArgumentException("Numero de fuerza negativo");
        }
        this.fuerza = fuerza;
    }

    @Override
    public int calcularDaño() {
        return fuerza + 2 * getNivel();
    }
}
