package org.example.personajes;

import org.example.loot.Arma;
import org.example.loot.Inventario;
import org.example.loot.Objeto;

import java.util.Collections;
import java.util.List;

public abstract class Personaje extends Combatiente {

    private Inventario inventario;
    private Equipo equipo;
    private Arma armaEquipada;

    public Personaje(String nombre, int nivel, int vidaMaxima) {
        super(nombre, nivel, vidaMaxima);
        inventario = new Inventario();
    }


    public void usarObjeto(Objeto o) {
        if(o == null){
            throw new IllegalArgumentException("Objeto no puede ser null");
        }
        if(inventario == null){
            throw new IllegalStateException("El personaje fue eliminado y ya no tiene inventario");
        }
        if(!inventario.getObjetos().contains(o)){
            throw new IllegalStateException("No puede usar un objeto que no este en su inventario");
        }
        o.usar(this);
    }

    public void agregarAlInventario(Objeto o) {
        if(o == null){
            throw new IllegalArgumentException("Objeto no puede ser null");
        }
        if(inventario == null){
            throw new IllegalStateException("El personaje fue eliminado y ya no tiene inventario");
        }
        inventario.agregarObjeto(o);
    }

    public void quitarDelInventario(Objeto o) {
        if(inventario == null){
            throw new IllegalStateException("El personaje fue eliminado y ya no tiene inventario");
        }
        inventario.quitarObjeto(o);
    }

    public List<Objeto> soltarObjetos() {
        if(inventario == null){
            throw new IllegalStateException("El personaje fue eliminado y ya no tiene inventario");
        }
        List<Objeto> obj = inventario.vaciar();
        inventario = null;
        armaEquipada = null;
        return obj;
    }

    public void equiparArma(Arma arma) {
        if (arma == null) {
            throw new IllegalArgumentException("El arma no puede ser null");
        }
        if(inventario == null){
            throw new IllegalStateException("El personaje fue eliminado y ya no tiene inventario");
        }
        if (!inventario.getObjetos().contains(arma)) {
            throw new IllegalStateException("No puede usar un arma que no este en su inventario");
        }
        this.armaEquipada = arma;
    }

    public boolean tieneInventario(){
        return inventario != null;
    }

    public boolean tieneEquipo(){
        return equipo != null;
    }

    @Override
    public int atacar(Combatiente c, int bonus) {
        return super.atacar(c, bonus + getDañoArma());
    }

    private int getDañoArma() {
        return (armaEquipada == null) ? 0 : armaEquipada.getDañoBase();
    }

    public Equipo getEquipo() {
        return equipo;
    }

    void setEquipo(Equipo equipo) {
        this.equipo = equipo;
    }

    public List<Objeto> getObjetosInventario() {
        if(inventario == null) return (List.of());
        return inventario.getObjetos();
    }

    @Override
    public String toString() {
        return super.toString();
    }
}
