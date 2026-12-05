package org.example.personajes;

import org.example.loot.Arma;
import org.example.loot.Inventario;
import org.example.loot.Objeto;

import java.util.List;

public abstract class Personaje extends Combatiente {

    private Inventario inventario;
    private Equipo equipo;
    private Arma armaEquipada;

    public Personaje(String nombre, int nivel){
        super(nombre, nivel);
        inventario = new Inventario();
    }


    public void usarObjeto(Objeto o){
        o.usar(this);
    }

    public void agregarAlInventario(Objeto o){
        if(o == null){
            throw new IllegalArgumentException("El obejto no puede ser null");
        }
        inventario.agregarObjeto(o);
    }

    public void quitarDelInventario(Objeto o){
        inventario.quitarObjeto(o);
    }

    public List<Objeto> soltarObjetos(){
        return inventario.getObjetos();
    }

    public void equiparArma(Arma arma){
        if(arma == null ){
            throw new IllegalArgumentException("El arma no puede ser null");
        }
        if(!inventario.getObjetos().contains(arma)){
            throw new IllegalStateException("No puede usar un arma que no este en su inventario");
        }
        this.armaEquipada = arma;
    }

    @Override
    public int atacar(Combatiente c, int bonus) {
        return super.atacar(c, bonus + getDañoArma());
    }

    private int getDañoArma(){
        return (armaEquipada == null) ? 0 : armaEquipada.getDañoBase();
    }

    public void setEquipo(Equipo equipo) {
        this.equipo = equipo;
    }


}
