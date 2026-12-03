package org.example.loot;

import java.util.ArrayList;
import java.util.List;

public class Invetario {

    private List<Objeto> objetos;

    public Invetario(){
        objetos = new ArrayList<>();
    }

    public void agregarObjeto(Objeto o){
        objetos.add(o);
    }

    public List<Objeto> getObjetos() {
        return objetos;
    }
}
