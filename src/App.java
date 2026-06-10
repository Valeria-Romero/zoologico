
import com.valeria.zoo.animales.Gorila;
import com.valeria.zoo.animales.Murcielago;

public class App {
    public static void main(String[] args) throws Exception {

        Murcielago bruce = new Murcielago(150, "Bruce");
        Murcielago maria = new Murcielago(100, "Maria");
        System.out.println("Info Bruce");
        bruce.mostrarEnergia();
        bruce.atacarCiudad();
        bruce.mostrarEnergia();
        bruce.comerHumanos();
        bruce.mostrarEnergia();
        bruce.volar();
        bruce.mostrarEnergia();
        System.out.println("Info Maria");
        maria.mostrarEnergia();

        System.out.println("Atacando");
        bruce.atacarAnimal(maria);

        Gorila donkey = new Gorila(300, "Donkey");
        donkey.subirEdificio();
        donkey.comerBanano();
        donkey.tirarAlgo();
        donkey.mostrarEnergia();
    }
}
