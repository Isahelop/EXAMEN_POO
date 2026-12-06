package org.example.loot;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Inventario {
    private static final int CAPACIDAD_MAXIMA = 50;
    private int pesoActual;
    private final List<Objeto> objetos;

    public Inventario(){
        objetos = new ArrayList<>();
        this.pesoActual = 0;
    }

    public void agregarObjeto(Objeto o){
        if(pesoActual + o.getPeso() > CAPACIDAD_MAXIMA){
            throw new IllegalArgumentException("Sobrepasa el limite de peso");
        }
        objetos.add(o);
        this.pesoActual += o.getPeso();
    }

    public void quitarObjeto(Objeto o){
        if(o == null || !objetos.contains(o)){
            throw new IllegalArgumentException("Objeto no encontrado en este inventario");
        }
        objetos.remove(o);
        this.pesoActual -= o.getPeso();
    }

    public int getPesoActual() {
        return pesoActual;
    }

    public List<Objeto> getObjetos() {
        return Collections.unmodifiableList(objetos);
    }

    public List<Objeto> vaciar(){
        List<Objeto> objs = new ArrayList<>(objetos);
        objetos.clear();
        this.pesoActual = 0;
        return objs;
    }




}
