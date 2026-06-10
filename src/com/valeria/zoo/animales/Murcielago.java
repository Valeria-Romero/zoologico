package com.valeria.zoo.animales;

import com.valeria.zoo.Mamifero;

public class Murcielago extends Mamifero{
    public Murcielago(int nivelEnergia, String nombre){
        super(nivelEnergia, nombre);
    }

    public void volar(){
        System.out.println("Woooo estoy volando");
        nivelEnergia -= 50;
    }

    public void comerHumanos(){
        System.out.println("Yummy");
        nivelEnergia += 25;
    }

    public void atacarCiudad(){
        System.out.println("Ayuda un murcielago gigantes nos ataca");
        nivelEnergia -= 100;
    }


}
