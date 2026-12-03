package org.example.personajes;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Equipo {
    List<Jugador> equipo;

    public Equipo(){
        equipo = new ArrayList<>();
    }

    public void agregarJugador(Jugador j){
        if(equipo.size() > 3){
            throw new IllegalStateException("Equipo lleno");
        }
        equipo.add(j);
    }

    public void vaciarEquipo(){
        equipo.clear();
    }

    public List<Jugador> getEquipo() {
        return Collections.unmodifiableList(equipo);
    }
}
