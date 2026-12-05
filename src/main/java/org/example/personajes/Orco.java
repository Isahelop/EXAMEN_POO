package org.example.personajes;

public class Orco extends Enemigo{

    public Orco(String nombre, int nivel){
        super(nombre, nivel);
    }

    @Override
    public int calcularDaño() {
        return getDAÑO_DEFECTO() * getNivel();
    }

}
