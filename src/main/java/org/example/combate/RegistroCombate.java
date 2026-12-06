package org.example.combate;

public final class RegistroCombate {
    private final String atacante;
    private final String objetivo;
    private final int daño;

    public RegistroCombate(String atacante, String objetivo, int daño){
        if(atacante == null || atacante.isBlank()){
            throw new IllegalArgumentException("El atacante no puede estar vacio o null");
        }
        this.atacante = atacante;

        if(objetivo == null || objetivo.isBlank()){
            throw new IllegalArgumentException("El objetivo no puedes estar vacio o null");
        }
        this.objetivo = objetivo;

        if(daño < 0){
            throw new IllegalArgumentException("El daño es negativo");
        }
        this.daño = daño;
    }

    public String getAtacante() {
        return atacante;
    }

    public String getObjetivo() {
        return objetivo;
    }

    public int getDaño() {
        return daño;
    }

    @Override
    public String toString() {
        return atacante + " atacó a " + objetivo  + ": " + daño + " de daño.";
    }
}
