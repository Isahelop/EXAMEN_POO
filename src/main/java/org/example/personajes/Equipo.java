package org.example.personajes;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Equipo {
    private final int MAXIMO_INTEGRANTES = 3;
    private List<Personaje> integrantes;

    public Equipo(){
        integrantes = new ArrayList<>();
    }

    public void agregarPersonaje(Personaje p){
        if(integrantes.size() >= MAXIMO_INTEGRANTES){
            throw new IllegalStateException("Equipo lleno");
        }
        integrantes.add(p);
    }

    public void quitarPersonaje(Personaje p){
        if(p == null || !getIntegrantes().contains(p)){
            throw new IllegalArgumentException("El personaje no esta en este equipo");
        }
        integrantes.remove(p);
    }

    public void disolver(){
        integrantes.clear();
    }

    public List<Personaje> getIntegrantes() {
        return Collections.unmodifiableList(integrantes);
    }
}
