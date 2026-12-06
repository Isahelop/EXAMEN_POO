package org.example.personajes;

import org.example.loot.Arma;
import org.example.loot.Pocion;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PersonajeTest {

    @Test
    @DisplayName("Guerrero ataca con fuerza + 2 x nivel")
    void ataqueGuerrero() {
        Guerrero guerrero = new Guerrero("Diego", 3, 10);

        assertEquals(10 + 2 * 3, guerrero.calcularDaño());
    }

    @Test
    @DisplayName("Mago ataca con 2 x poderMagico + nivel y sin maná su ataque es 0")
    void ataqueMagoSinMana() {
        Mago mago = new Mago("Isahel", 1, 5);
        Dragon dragon = new Dragon("Kragor", 1);

        assertEquals(2 * 5 + 1, mago.calcularDaño());

        // 50 de maná / 15 por hechizo = 3 hechizos
        for (int i = 0; i < 3; i++) {
            assertEquals(11, mago.atacar(dragon));
        }

        assertEquals(0, mago.calcularDaño());
        assertEquals(0, mago.atacar(dragon));
    }

    @Test
    @DisplayName("Arquero ataca con punteria + nivel y sin flechas su ataque es 0")
    void ataqueArqueroSinFlechas() {
        Arquero arquero = new Arquero("Rafa", 1, 1);
        Dragon dragon = new Dragon("Kragor", 1);

        assertEquals(1 + 1, arquero.calcularDaño());

        // Tiene 10 flechas
        for (int i = 0; i < 10; i++) {
            assertEquals(2, arquero.atacar(dragon));
        }

        assertEquals(0, arquero.calcularDaño());
        assertEquals(0, arquero.atacar(dragon));
    }

    @Test
    @DisplayName("El arma equipada se suma al ataque del personaje")
    void armaEquipadaSumaDano() {
        Guerrero guerrero = new Guerrero("Diego", 1, 10);
        Arma espada = new Arma("Espada", 5, 7);
        guerrero.agregarAlInventario(espada);
        guerrero.usarObjeto(espada);

        Orco orco = new Orco("Grok", 1);

        // (10 + 2 x 1) + 7 de la espada
        assertEquals(19, guerrero.atacar(orco));
        assertEquals(80 - 19, orco.getVidaActual());
    }

    @Test
    @DisplayName("recibirDaño no deja la vida por debajo de 0")
    void recibirDanoNoBajaDeCero() {
        Guerrero guerrero = new Guerrero("Diego", 1, 10);

        guerrero.recibirDaño(1000);

        assertEquals(0, guerrero.getVidaActual());
        assertFalse(guerrero.estaVivo());
    }

    @Test
    @DisplayName("La poción no excede la vida máxima y se consume al usarse")
    void pocionNoExcedeVidaMaximaYSeConsume() {
        Guerrero guerrero = new Guerrero("Diego", 1, 10);
        Pocion pocion = new Pocion("Poción", 2, 50);
        guerrero.agregarAlInventario(pocion);

        guerrero.recibirDaño(10);
        guerrero.usarObjeto(pocion);

        assertEquals(guerrero.getVidaMaxima(), guerrero.getVidaActual());
        assertFalse(guerrero.getObjetosInventario().contains(pocion));
    }
}
