package org.example.personajes;

public class Mago extends Personaje{

    private static final int COSTO_HECHIZO = 15;
    private int poderMagico;
    private int mana;

    public Mago(String nombre, int nivel, int poderMagico){
        super(nombre, nivel,120);
        if (poderMagico < 0){
            throw new IllegalArgumentException("El valor de Poder es negativo");
        }
        this.poderMagico = poderMagico;
        this.mana = 50;
    }

    @Override
    public int calcularDaño() {
        return (mana >= COSTO_HECHIZO) ? 2 * poderMagico + getNivel() : 0;
    }

    @Override
    protected void consumirRecurso() {
        mana -= COSTO_HECHIZO;
    }
}
