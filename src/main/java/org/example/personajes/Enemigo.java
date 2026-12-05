package org.example.personajes;

public abstract class Enemigo extends Combatiente{

    private final int DAÑO_DEFECTO = 20;

    public Enemigo(String nombre, int nivel){
        super(nombre, nivel);
    }

    public int getDAÑO_DEFECTO() {
        return DAÑO_DEFECTO;
    }
}
