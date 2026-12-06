package modelo;
import contratos.*;

public class Pato extends Ave implements Volador, Nadador, Caminante {

    public Pato(int id, String nombre, int edad, double peso, int energia, String habitat, double envergaduraAlas) {
        super(id, nombre, edad, peso, energia, habitat, envergaduraAlas);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + ": Cuac cuac!");
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Pato";
    }

    @Override
    public Pato copia() {
        Pato p = new Pato(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getEnvergaduraAlas());
        p.setCantidadAlimentos(getCantidadAlimentos());
        return p;
    }

    @Override
    public void caminar() {
        if (consumirEnergia(5)) System.out.println(getNombre() + ": Camina");
    }

    @Override
    public void nadar() {
        if (consumirEnergia(10)) System.out.println(getNombre() + ": Nada");
    }

    @Override
    public void volar() {
        if (consumirEnergia(15)) System.out.println(getNombre() + ": Vuela");
    }
}