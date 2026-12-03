package org.example.loot;

import org.example.personajes.Jugador;

public abstract class Objeto {
    private String nombre;
    private int peso;

    public Objeto(String nombre, int peso){
        if(nombre == null || nombre.isBlank()){
            throw new IllegalArgumentException("Nombre vacio");
        }
        this.nombre = nombre;
        if(peso < 0){
            throw new IllegalArgumentException("Peso negativo");
        }
        this.peso = peso;
    }

    public abstract void usar(Jugador j);

}
