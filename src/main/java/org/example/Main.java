package org.example;


import org.example.combate.Mazmorra;
import org.example.combate.RegistroCombate;
import org.example.loot.Arma;
import org.example.loot.Objeto;
import org.example.loot.Pocion;
import org.example.personajes.*;

import java.util.List;


public class Main {
    public static void main(String[] args) {

        System.out.println("=====1. Creación de personajes e inventarios======");

        //Creacion de los personajes
        Personaje isahel = new Mago("Isahel", 5, 15);
        Personaje rafa = new Arquero("Rafa", 5, 10);
        Personaje diego = new Guerrero("Diego", 2, 20);

        //Creacion de los objetos
        Objeto hacha = new Arma("Hacha", 5, 10);
        Objeto martillo = new Arma("Martillo", 8, 15);
        Objeto lanza = new Arma("Lanza",8,5);

        Pocion pocionDeVitalidad = new Pocion("Poción de Vitalidad", 3,20);
        Pocion lagrimaDeFenix = new Pocion("Lágrima de Fénix",4,50);

        //Asignacion de Objetos a cada personaje
        diego.agregarAlInventario(martillo);
        diego.usarObjeto(martillo);
        rafa.agregarAlInventario(hacha);
        rafa.usarObjeto(hacha);
        rafa.agregarAlInventario(pocionDeVitalidad);
        isahel.agregarAlInventario(lagrimaDeFenix);
        isahel.agregarAlInventario(lanza);
        isahel.usarObjeto(lanza);

        //Creacion de objeto que sobrepasa el peso del inventario
        Objeto ariete = new Arma("Ariete",51,100);
        //Probar que funcione la excepcion
        try{
            rafa.agregarAlInventario(ariete);
        }
        catch (IllegalArgumentException e){
            System.out.println("No se pudo agregar "+ ariete.getNombre() + " al inventario de " + rafa.getNombre()
                    + ": "+ e.getMessage());
        }
        //Imprimir el Inventario de cada personaje
        System.out.println("Inventario de " + diego.getNombre() + ": " + diego.getObjetosInventario());
        System.out.println("Inventario de " + rafa.getNombre() + ": " +  rafa.getObjetosInventario());
        System.out.println("Inventario de " + isahel.getNombre() + ": " + isahel.getObjetosInventario());

        System.out.println("\n=====2. Formación del equipo y mazmorra=====");
        //Creacion de Equipo
        Equipo dreamTeam = new Equipo();

        dreamTeam.agregarPersonaje(isahel);
        dreamTeam.agregarPersonaje(rafa);
        dreamTeam.agregarPersonaje(diego);

        //Exceder el limite de integrantes del equipo
        Personaje simon = new Guerrero("Simon",6,15);
        try{
            dreamTeam.agregarPersonaje(simon);
        }
        catch (IllegalStateException e){
            System.out.println("Error: "+ simon.getNombre() + " no puede entrar; " + e.getMessage());
        }
        System.out.println("Equipo: " + dreamTeam.getIntegrantes());

        Enemigo grok = new Orco("Grok",2);
        Enemigo kragor = new Dragon("Kragor",3);

        //Creacion de Mazmorra
        Mazmorra mazmorra1 = new Mazmorra(dreamTeam, List.of(grok,kragor));
        System.out.println("Mazmorra creada");
        System.out.println("====Enemigos====\n" + mazmorra1.getEnemigos());

        System.out.println("\n=====3. Combate en la mazmorra=====");
        int ronda = 1;
        boolean pocionUsada = false;

        while(!mazmorra1.haTerminado()) {
            System.out.println("\n--- Ronda " + ronda + " ---");
            mazmorra1.ejecutarRonda();

            if (!pocionUsada && rafa.estaVivo() && rafa.getVidaActual() < rafa.getVidaMaxima()) {
                int vidaAntes = rafa.getVidaActual();
                rafa.usarObjeto(pocionDeVitalidad);
                pocionUsada = true;
                System.out.println(rafa.getNombre() + " usa " + pocionDeVitalidad.getNombre() + ": " + vidaAntes + " -> " +
                        rafa.getVidaActual());
            }

            System.out.println("Equipo: " + List.of(isahel, rafa, diego));
            System.out.println("Enemigos: " + mazmorra1.getEnemigos());
            ronda++;
        }

        System.out.println("\n===== Resultado del combate =====");
        for (Personaje p : List.of(isahel,rafa,diego)){
            if(!p.estaVivo()){
                System.out.println(p.getNombre() + " fue eliminado. ¿Tiene inventario? " + p.tieneInventario());
            }
        }
        System.out.println("Objetos en el suelo: " + mazmorra1.getSuelo());

        System.out.println("\n===== 4. Fin de la mazmorra =====");

        dreamTeam.disolver();

        System.out.println("Equipo: " + dreamTeam.getIntegrantes());
        System.out.println("¿" + rafa.getNombre() + " tiene equipo? " + rafa.tieneEquipo());
        System.out.println("¿" + diego.getNombre() + " tiene equipo? " + diego.tieneEquipo());

        Equipo sobrevivientes = new Equipo();

        for(Personaje p : List.of(isahel,rafa,diego)){
            if(p.estaVivo()){
                sobrevivientes.agregarPersonaje(p);
            }
        }
        System.out.println("Nuevo equipo con los sobrevivientes: " + sobrevivientes.getIntegrantes());

        System.out.println("\n===== Historial de combates =====");
        int numero = 1;
        for(RegistroCombate registro : mazmorra1.getHistorial()){
            System.out.println(numero + ". " + registro);
            numero++;
        }
    }
}