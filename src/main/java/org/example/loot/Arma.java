package org.example.loot;

import org.example.personajes.Combatiente;
import org.example.personajes.Personaje;

public class Arma extends Objeto{
    private int dañoBase;

    public Arma(String nombre, int peso, int dañoBase){
        super(nombre, peso);
        if(dañoBase < 0 ){
            throw new IllegalArgumentException("Numero de daño base negativo");
        }
        this.dañoBase = dañoBase;
    }

    @Override
    public void usar(Personaje p) {
        p.equiparArma(this);
    }

    public int getDañoBase() {
        return dañoBase;
    }

    @Override
    public String toString() {
        return super.toString() + " [daño " + dañoBase + "]";
    }
}
