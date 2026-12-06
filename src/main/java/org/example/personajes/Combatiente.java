package org.example.personajes;


public abstract class Combatiente {
    private final String nombre;
    private int vidaActual;
    private static final int VIDA_MAXIMA = 100;
    private static final int VIDA_MINIMA = 0;
    private final int nivel;

    public Combatiente(String nombre, int nivel){
        if(nombre == null || nombre.isBlank()){
            throw new IllegalArgumentException("Nombre vacio");
        }
        this.nombre = nombre;

        this.vidaActual = 100;

        if(nivel < 0){
            throw new IllegalArgumentException("Numero de nivel negativo");
        }
        this.nivel = nivel;
    }


    public void recibirDaño(int cantidad){
        if(cantidad < 0 ){
            throw new IllegalArgumentException("La cantidad no puede ser negativa");
        }
        vidaActual = Math.max(vidaActual - cantidad, VIDA_MINIMA);
    }

    public void curar(int cantidad){
        if(cantidad < 0){
            throw new IllegalArgumentException("La cantidad no puede ser negativa");
        }
        if(!estaVivo()){
            throw new IllegalStateException("El Combatiente esta muerto, no se puede curar");
        }
        vidaActual = Math.min(vidaActual + cantidad, VIDA_MAXIMA);
    }

    public boolean estaVivo(){
        return vidaActual > VIDA_MINIMA;
    }

    public int atacar(Combatiente c){
        return atacar(c,0);
    }

    public int atacar(Combatiente c, int bonus){
        if(!estaVivo() || !c.estaVivo()) {
            return 0;
        }
        int dañoBase = calcularDaño();
        if(dañoBase == 0){
            return 0;
        }
        int dañoTotal = dañoBase + bonus;
        c.recibirDaño(dañoTotal);
        consumirRecurso();
        return dañoTotal;

    }

    public int getNivel() {
        return nivel;
    }

    public int getVidaActual() {
        return vidaActual;
    }

    public static int getVidaMinima() {
        return VIDA_MINIMA;
    }

    public String getNombre() {
        return nombre;
    }

    protected void consumirRecurso(){

    }
    public abstract int calcularDaño();
}
