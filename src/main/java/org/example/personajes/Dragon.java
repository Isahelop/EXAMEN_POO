package org.example.personajes;

public class Dragon extends Enemigo{

    public Dragon(String nombre, int nivel){
        super(nombre, nivel,170);
    }

    @Override
    public int calcularDaño() {
        return 2 * getDAÑO_DEFECTO() * getNivel();
    }
}
