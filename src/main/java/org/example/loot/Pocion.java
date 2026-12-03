package org.example.loot;

import org.example.personajes.Jugador;

public class Pocion extends Objeto {
    private int cantidad;

    public Pocion(String nombre, int peso, int cantidad){
        super(nombre,peso);
        if(cantidad < 0){
            throw new IllegalArgumentException("Cantidad negativa");
        }
        this.cantidad = cantidad;
    }

    @Override
    public void usar(Jugador j) {
        j.setVida_actual(j.getVida_actual() + cantidad);
    }
}
