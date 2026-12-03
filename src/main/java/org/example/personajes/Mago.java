package org.example.personajes;

public class Mago extends Jugador{

    private static final int MANA_MAXIMO = 50;
    private int mana;
    private int fza_hechizo;

    public Mago(String nombre, int nivel, int fza_hechizo){
        super(nombre,nivel);
        if(fza_hechizo < 0 ){
            throw new IllegalArgumentException("Numero negativo");
        }
        this.mana = MANA_MAXIMO;
    }

    @Override
    public int calcularDaño() {
        if(mana < 15){
            return 0;
        }
        return 2 * fza_hechizo + getNivel();
    }

    @Override
    public void atacar(Jugador j) {
        if(estaVivo()){
            mana -= 15;
            j.recibirDaño(calcularDaño());
        }
    }
}
