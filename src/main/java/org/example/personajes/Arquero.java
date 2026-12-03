package org.example.personajes;

public class Arquero extends Jugador{

    private int punteria;
    private int flechas;

    public Arquero(String nombre, int nivel, int punteria, int flechas){
        super(nombre, nivel);
        if(punteria < 0){
            throw new IllegalArgumentException("Numero de punteria negativo");
        }
        this.punteria = punteria;
        if(flechas < 0){
            throw new IllegalArgumentException("Numero de flechas negativo");
        }
        this.flechas = flechas;
    }

    @Override
    public int calcularDaño() {
        return punteria + getNivel();
    }

    @Override
    public void atacar(Jugador j) {
        j.recibirDaño(calcularDaño());
        flechas--;
    }
}
