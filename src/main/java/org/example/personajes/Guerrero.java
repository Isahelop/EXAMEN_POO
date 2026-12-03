package org.example.personajes;

public class Guerrero extends Jugador{

    private int fuerza;

    public Guerrero(String nombre, int nivel, int fuerza){
        super(nombre, nivel);
        if(fuerza < 0 ){
            throw new IllegalArgumentException("Numero negativo");
        }
        this.fuerza = fuerza;
    }

    @Override
    public int calcularDaño() {
        return fuerza + 2 * getNivel();
    }

    @Override
    public void atacar(Jugador j) {
        if(estaVivo()){
            j.recibirDaño(calcularDaño());
        }
    }
}
