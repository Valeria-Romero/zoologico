package com.valeria.zoo;

public class Mamifero {
    public int nivelEnergia = 100;
    public String nombre;

    public int getNivelEnergia() {
        return nivelEnergia;
    }

    public void setNivelEnergia(int nivelEnergia) {
        this.nivelEnergia = nivelEnergia;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Mamifero(int nivelEnergia, String nombre){
        this.nivelEnergia = nivelEnergia;
        this.nombre = nombre;
    }

    public void mostrarEnergia(){
        System.out.println("El nivel de energia de " + nombre + " es " + nivelEnergia);
    }

    // Metodo para atacar a otro animal
    public void atacarAnimal(Mamifero animal){
        System.out.println("Esta atacando a " + animal.getNombre());
        animal.nivelEnergia -= 20;
        animal.mostrarEnergia();
    }
}
