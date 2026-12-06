package org.example.personajes;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Equipo {
    private static final int MAXIMO_INTEGRANTES = 3;
    private final List<Personaje> integrantes;

    public Equipo(){
        integrantes = new ArrayList<>();
    }

    public void agregarPersonaje(Personaje p){
        if(p == null){
            throw new IllegalArgumentException("El personaje no puede ser null");
        }
        if(getIntegrantes().contains(p)){
            throw new IllegalStateException("El personaje ya esta en este equipo");
        }
        if(integrantes.size() >= MAXIMO_INTEGRANTES){
            throw new IllegalStateException("Equipo lleno");
        }
        if(p.tieneEquipo()){
            p.getEquipo().quitarPersonaje(p);
        }
        integrantes.add(p);
        p.setEquipo(this);
    }

    public void quitarPersonaje(Personaje p){
        if(p == null){
            throw new IllegalArgumentException("El personaje no puede ser null");
        }
        if(!getIntegrantes().contains(p)){
            throw new IllegalArgumentException("El personaje no esta en este equipo");
        }
        integrantes.remove(p);
        p.setEquipo(null);
    }

    public void disolver(){
        for(Personaje integrante : integrantes){
            integrante.setEquipo(null);
        }
        integrantes.clear();
    }

    public List<Personaje> getIntegrantes() {
        return Collections.unmodifiableList(integrantes);
    }
}
