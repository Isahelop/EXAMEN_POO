package org.example.personajes;

public class Dragon extends Jugador{

    private int ataque;

    public Dragon(String nombre, int nivel,int ataque){
        super(nombre,nivel);
        if(ataque < 0){
            throw new IllegalArgumentException("Ataque negativo");
        }
        this.ataque = ataque;
    }
    @Override
    public void atacar(Jugador j) {

    }

    @Override
    public int calcularDaño() {
        return 0;
    }
}
