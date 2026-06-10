package com.valeria.zoo.animales;

import com.valeria.zoo.Mamifero;

public class Gorila extends Mamifero{
    public Gorila (int nivelEnergia, String nombre){
        super(nivelEnergia, nombre);
    }

    public void tirarAlgo(){
        System.out.println(this.getNombre() + " está tirando cosas");
        nivelEnergia -= 10;
    }

    public void comerBanano(){
        System.out.println("\nComiendo banano y recuperando energia");
        nivelEnergia += 10;
    }

    public void subirEdificio(){
        System.out.println("Escalando el Empire State ñ");
        nivelEnergia -= 15;
    }
}
