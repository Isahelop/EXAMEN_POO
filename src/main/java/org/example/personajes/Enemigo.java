package org.example.personajes;

public abstract class Enemigo extends Combatiente{

    private static final int DAÑO_DEFECTO = 10;

    public Enemigo(String nombre, int nivel, int vidaMaxima){
        super(nombre, nivel, vidaMaxima);
    }

    public int getDAÑO_DEFECTO() {
        return DAÑO_DEFECTO;
    }
}
