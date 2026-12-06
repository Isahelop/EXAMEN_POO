package org.example.personajes;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EquipoTest {

    @Test
    @DisplayName("Equipo rechaza al cuarto integrante")
    void rechazaCuartoMiembro() {
        Equipo equipo = new Equipo();
        equipo.agregarPersonaje(new Guerrero("Diego", 1, 10));
        equipo.agregarPersonaje(new Mago("Isahel", 1, 10));
        equipo.agregarPersonaje(new Arquero("Rafa", 1, 10));

        Guerrero simon = new Guerrero("Simon", 1, 10);

        assertThrows(IllegalStateException.class, () -> equipo.agregarPersonaje(simon));
        assertEquals(3, equipo.getIntegrantes().size());
        assertFalse(simon.tieneEquipo());
    }

    @Test
    @DisplayName("Al agregar un personaje a otro equipo, deja el anterior")
    void cambioDeEquipo() {
        Equipo equipoA = new Equipo();
        Equipo equipoB = new Equipo();
        Guerrero diego = new Guerrero("Diego", 1, 10);

        equipoA.agregarPersonaje(diego);
        equipoB.agregarPersonaje(diego);

        assertFalse(equipoA.getIntegrantes().contains(diego));
        assertTrue(equipoB.getIntegrantes().contains(diego));
        assertSame(equipoB, diego.getEquipo());
    }

    @Test
    @DisplayName("Disolver el equipo conserva a los personajes y los deja sin equipo")
    void disolverConservaPersonajes() {
        Equipo equipo = new Equipo();
        Guerrero diego = new Guerrero("Diego", 1, 10);
        equipo.agregarPersonaje(diego);

        equipo.disolver();

        assertTrue(equipo.getIntegrantes().isEmpty());
        assertFalse(diego.tieneEquipo());
        assertTrue(diego.estaVivo());

        // Puede entrar a un equipo nuevo
        Equipo nuevo = new Equipo();
        nuevo.agregarPersonaje(diego);
        assertSame(nuevo, diego.getEquipo());
    }
}
