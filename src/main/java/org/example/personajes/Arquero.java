package org.example.personajes;

public class Arquero extends Personaje{
    private int punteria;
    private int flechas;

    public Arquero(String nombre, int nivel, int punteria){
        super(nombre, nivel,100);
        if(punteria < 0){
            throw new IllegalArgumentException("Numero de punteria negativo");
        }
        this.punteria = punteria;
        this.flechas = 10;
    }

    @Override
    public int calcularDaño() {
        return (flechas > 0) ? punteria + getNivel() : 0;
    }

    @Override
    protected void consumirRecurso() {
        flechas--;
    }
}
