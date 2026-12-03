package org.example.loot;

import org.example.personajes.Jugador;

public class Arma extends Objeto {
    private int daño_base;

    public Arma(String nombre, int peso, int daño_base){
        super(nombre,peso);
        if(daño_base < 0){
            throw new IllegalArgumentException("Peso negativo");
        }
        this.daño_base = daño_base;
    }

    @Override
    public void usar(Jugador j) {
    }
}
