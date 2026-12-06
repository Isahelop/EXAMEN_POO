package org.example.combate;

import org.example.loot.Arma;
import org.example.loot.Pocion;
import org.example.personajes.Arquero;
import org.example.personajes.Dragon;
import org.example.personajes.Equipo;
import org.example.personajes.Guerrero;
import org.example.personajes.Orco;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MazmorraTest {

    @Test
    @DisplayName("Mazmorra registra atacante, objetivo y daño de cada ataque")
    void registraCombate() {
        Guerrero diego = new Guerrero("Diego", 1, 10);   // ataque: 10 + 2 x 1 = 12
        Orco grok = new Orco("Grok", 1);                  // ataque: 10 x 1 = 10
        Equipo equipo = new Equipo();
        equipo.agregarPersonaje(diego);
        Mazmorra mazmorra = new Mazmorra(equipo, List.of(grok));

        mazmorra.ejecutarRonda();

        List<RegistroCombate> historial = mazmorra.getHistorial();
        assertEquals(2, historial.size());

        RegistroCombate ataqueDiego = historial.get(0);
        assertEquals("Diego", ataqueDiego.getAtacante());
        assertEquals("Grok", ataqueDiego.getObjetivo());
        assertEquals(12, ataqueDiego.getDaño());

        RegistroCombate ataqueGrok = historial.get(1);
        assertEquals("Grok", ataqueGrok.getAtacante());
        assertEquals("Diego", ataqueGrok.getObjetivo());
        assertEquals(10, ataqueGrok.getDaño());
    }

    @Test
    @DisplayName("Al eliminar a un personaje, sus objetos pasan al suelo y su inventario deja de existir")
    void objetosPasanAlSueloAlMorir() {
        Arquero rafa = new Arquero("Rafa", 1, 1);         // 100 de vida
        Arma arco = new Arma("Arco", 4, 3);
        Pocion pocion = new Pocion("Poción", 2, 20);
        rafa.agregarAlInventario(arco);
        rafa.agregarAlInventario(pocion);

        Dragon kragor = new Dragon("Kragor", 5);          // ataque: 2 x 10 x 5 = 100
        Equipo equipo = new Equipo();
        equipo.agregarPersonaje(rafa);
        Mazmorra mazmorra = new Mazmorra(equipo, List.of(kragor));

        mazmorra.ejecutarRonda();

        assertFalse(rafa.estaVivo());
        assertFalse(rafa.tieneInventario());
        assertTrue(mazmorra.getSuelo().containsAll(List.of(arco, pocion)));
    }

    @Test
    @DisplayName("El historial se consulta como lista de solo lectura")
    void historialEsDeSoloLectura() {
        Equipo equipo = new Equipo();
        equipo.agregarPersonaje(new Guerrero("Diego", 1, 10));
        Mazmorra mazmorra = new Mazmorra(equipo, List.of(new Orco("Grok", 1)));

        assertThrows(UnsupportedOperationException.class,
                () -> mazmorra.getHistorial().add(new RegistroCombate("X", "Y", 1)));
    }

    @Test
    @DisplayName("Al terminar la mazmorra se disuelve el equipo sin eliminar a los personajes")
    void simularDisuelveEquipo() {
        Guerrero diego = new Guerrero("Diego", 5, 30);
        Equipo equipo = new Equipo();
        equipo.agregarPersonaje(diego);
        Mazmorra mazmorra = new Mazmorra(equipo, List.of(new Orco("Grok", 1)));

        mazmorra.simular();

        assertTrue(mazmorra.haTerminado());
        assertTrue(equipo.getIntegrantes().isEmpty());
        assertFalse(diego.tieneEquipo());
        assertTrue(diego.estaVivo());
    }
}
