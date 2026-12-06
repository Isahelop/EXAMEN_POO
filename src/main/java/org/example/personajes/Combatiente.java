package org.example.personajes;


public abstract class Combatiente {
    private final String nombre;
    private int vidaActual;
    private final int vidaMaxima;
    private static final int VIDA_MINIMA = 0;
    private final int nivel;

    public Combatiente(String nombre, int nivel, int vidaMaxima){
        if(nombre == null || nombre.isBlank()){
            throw new IllegalArgumentException("Nombre vacio");
        }
        this.nombre = nombre;

        if(nivel <= 0){
            throw new IllegalArgumentException("Numero de nivel menor o igual a 0");
        }
        this.nivel = nivel;
        if(vidaMaxima <= 0){
            throw new IllegalArgumentException("La vida maxima no puede ser menor o igual a 0");
        }
        this.vidaMaxima = vidaMaxima;
        this.vidaActual = vidaMaxima;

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
        vidaActual = Math.min(vidaActual + cantidad, vidaMaxima);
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

    public int getVidaMaxima() {
        return vidaMaxima;
    }

    public String getNombre() {
        return nombre;
    }

    protected void consumirRecurso(){}

    public abstract int calcularDaño();

    @Override
    public String toString() {
        return "(" + nombre  + " [" + getClass().getSimpleName() +  "] " + vidaActual + "/" + vidaMaxima + ")";
    }
}
