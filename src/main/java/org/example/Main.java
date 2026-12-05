package org.example;


import org.example.personajes.Arquero;
import org.example.personajes.Combatiente;
import org.example.personajes.Guerrero;
import org.example.personajes.Mago;

public class Main {
    public static void main(String[] args) {

        System.out.println("=====Prueba parcial======");

        try {
            Combatiente c1 = new Mago("Isahel", 5, 15);
            Combatiente c2 = new Arquero("Rafa", 5, 10);
            Combatiente c3 = new Guerrero("Diego", 14, 20);
        }catch (IllegalArgumentException e){
            System.out.println("Error: " + e.getMessage());
        }
        catch (IllegalStateException e){
            System.out.println("Error: " +  e.getMessage());
        }



    }
}