package org.example.loot;

import org.example.personajes.Personaje;

public class Pocion extends Objeto{

    private int cantidadCura;

    public Pocion(String nombre, int peso, int cantidadCura){
        super(nombre, peso);
        if(cantidadCura < 0){
            throw new IllegalArgumentException("Numero de curacion negativo");
        }
        this.cantidadCura = cantidadCura;
    }

    @Override
    public void usar(Personaje p) {
        p.curar(cantidadCura);
        p.quitarDelInventario(this);
    }

    @Override
    public String toString() {
        return super.toString() + " [cura " + cantidadCura + "]";
    }
}
