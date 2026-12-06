package org.example.loot;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class InventarioTest {

    @Test
    @DisplayName("Inventario rechaza un objeto que excede su capacidad")
    void rechazaObjetoQueExcedeCapacidad() {
        Inventario inventario = new Inventario();
        inventario.agregarObjeto(new Arma("Espada", 40, 10));

        Arma ariete = new Arma("Ariete", 20, 100);

        assertThrows(IllegalArgumentException.class, () -> inventario.agregarObjeto(ariete));
        assertEquals(40, inventario.getPesoActual());
        assertFalse(inventario.getObjetos().contains(ariete));
    }

    @Test
    @DisplayName("Agregar y quitar objetos actualiza el peso actual")
    void agregarYQuitarActualizaPeso() {
        Inventario inventario = new Inventario();
        Pocion pocion = new Pocion("Poción", 3, 20);

        inventario.agregarObjeto(pocion);
        assertEquals(3, inventario.getPesoActual());

        inventario.quitarObjeto(pocion);
        assertEquals(0, inventario.getPesoActual());
        assertTrue(inventario.getObjetos().isEmpty());
    }
}
