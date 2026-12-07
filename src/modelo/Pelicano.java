package modelo;
import contratos.*;

public class Pelicano extends Ave implements Volador, Nadador, Caminante {

    public Pelicano(int id, String nombre, int edad, double peso, int energia, String habitat, double envergaduraAlas) {
        super(id, nombre, edad, peso, energia, habitat, envergaduraAlas);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + ": ¡Graznido!");
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Pelícano";
    }

    @Override
    public Pelicano copia() {
        Pelicano p = new Pelicano(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getEnvergaduraAlas());
        p.setCantidadAlimentos(getCantidadAlimentos());
        return p;
    }

    @Override
    public void caminar() {
        if (consumirEnergia(5)){
            System.out.println(getNombre() + " camina.");
        }
    }

    @Override
    public void nadar() {
        if (consumirEnergia(10)){
            System.out.println(getNombre() + " nada.");
        }
    }

    @Override
    public void volar() {
        if (consumirEnergia(15)){
            System.out.println(getNombre() + " vuela.");
        }
    }
}
