package org.example.personajes;

import org.example.loot.Invetario;
import org.example.loot.Objeto;

import java.util.List;

public abstract class Jugador {
    private String nombre;
    private int vida_actual;
    public static final int VIDA_MAXIMA = 100;
    public static final int VIDA_MINIMA = 0;
    private int nivel;
    private Invetario inventario;

    public Jugador(String nombre,int nivel){
        if(nombre == null || nombre.isBlank()){
            throw new IllegalArgumentException("Nombre vacio");
        }
        this.nombre = nombre;
        if(nivel < 0){
            throw new IllegalArgumentException("Numero negativo");
        }
        this.nivel = nivel;
        this.vida_actual = 100;
        inventario = new Invetario();
    }

    public boolean estaVivo(){
        return vida_actual > VIDA_MINIMA;
    }

    public void recibirDaño(int cantidad){
        this.vida_actual = Math.max(vida_actual - cantidad,VIDA_MINIMA);
    }

    public int getNivel() {
        return nivel;
    }

    public int getVida_actual() {
        return vida_actual;
    }

    public void setVida_actual(int vida_actual) {
        this.vida_actual = Math.min(vida_actual, VIDA_MAXIMA);
    }

    public void agregarAlInventario(Objeto o){
        inventario.agregarObjeto(o);
    }

    public List<Objeto> getInventario() {
        return inventario.getObjetos();
    }

    public abstract int calcularDaño();
    public abstract void atacar(Jugador j);

    @Override
    public String toString() {
        return "Jugador{" +
                "nombre='" + nombre + '\'' +
                ", vida_actual=" + vida_actual +
                ", nivel=" + nivel +
                ", inventario=" + inventario +
                '}';
    }
}
