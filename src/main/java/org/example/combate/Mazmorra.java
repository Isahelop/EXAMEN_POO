package org.example.combate;

import org.example.loot.Objeto;
import org.example.personajes.Combatiente;
import org.example.personajes.Enemigo;
import org.example.personajes.Equipo;
import org.example.personajes.Personaje;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Mazmorra {
    private static final int MAX_RONDAS = 100;
    private final Equipo equipo;
    private final List<Enemigo> enemigos;
    private final List<RegistroCombate> historial;
    private final List<Objeto> suelo;

    public Mazmorra(Equipo equipo, List<Enemigo> enemigos) {
        if (equipo == null) {
            throw new IllegalArgumentException("El equipo no puede ser null");
        }
        this.equipo = equipo;
        if (enemigos == null || enemigos.isEmpty()) {
            throw new IllegalArgumentException("Los enemigos no pueden ser null o estar vacio");
        }
        this.enemigos = new ArrayList<>(enemigos);
        historial = new ArrayList<>();
        suelo = new ArrayList<>();
    }

    public void ejecutarRonda() {
        for (Personaje p : equipo.getIntegrantes()) {
            if (!p.estaVivo()) continue;
            Combatiente objetivo = primerEnemigoVivo();
            if (objetivo == null) return;
            registrarAtaque(p, objetivo);
        }
        for(Enemigo enemigo : enemigos){
            if(!enemigo.estaVivo()) continue;
            Personaje objetivo = primerPersonajeVivo();
            if(objetivo == null) return;
            registrarAtaque(enemigo, objetivo);
            if(!objetivo.estaVivo()){
                suelo.addAll(objetivo.soltarObjetos());
            }
        }
    }

    private Combatiente primerEnemigoVivo() {
        for (Enemigo enemigo : enemigos) {
            if (enemigo.estaVivo()) return enemigo;
        }
        return null;
    }

    private Personaje primerPersonajeVivo() {
        for (Personaje p : equipo.getIntegrantes()) {
            if (p.estaVivo()) return p;
        }
        return null;
    }

    public void simular() {
        int ronda = 0;
        while(!haTerminado() && ronda < MAX_RONDAS){
            ejecutarRonda();
            ronda++;
        }
        equipo.disolver();
    }

    public boolean haTerminado() {
        return !hayPersonajesVivos() || !hayEnemigosVivos();
    }

    private boolean hayEnemigosVivos() {
        return primerEnemigoVivo() != null;
    }

    private boolean hayPersonajesVivos() {
        return primerPersonajeVivo() != null;
    }

    private void registrarAtaque(Combatiente atacante, Combatiente objetivo) {
        int vidaAntes = objetivo.getVidaActual();
        int daño = atacante.atacar(objetivo);
        int vidaDespues = objetivo.getVidaActual();

        historial.add(new RegistroCombate(atacante.getNombre(), objetivo.getNombre(), vidaAntes - vidaDespues));
    }

    public List<RegistroCombate> getHistorial() {
        return Collections.unmodifiableList(historial);
    }

    public List<Objeto> getSuelo() {
        return Collections.unmodifiableList(suelo);
    }

    public List<Enemigo> getEnemigos() {
        return Collections.unmodifiableList(enemigos);
    }

}
