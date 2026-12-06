package org.example.loot;

import org.example.personajes.Personaje;

public abstract class Objeto {
    private String nombre;
    private int peso;

    public Objeto(String nombre, int peso){
        if(nombre == null || nombre.isBlank()){
            throw new IllegalArgumentException("Nombre de objeto vacio");
        }
        this.nombre = nombre;

        if(peso < 0){
            throw new IllegalArgumentException("Peso de objeto negativo");
        }
        this.peso = peso;
    }

    public int getPeso() {
        return peso;
    }

    public String getNombre() {
        return nombre;
    }

    public abstract void usar(Personaje p);

    @Override
    public String toString() {
        return nombre + " (peso " + peso + ")";
    }
}
