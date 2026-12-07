package modelo;
import contratos.*;

public class Pinguino extends Ave implements Nadador, Caminante, Buceador{

    public Pinguino(int id, String nombre, int edad, double peso, int energia, String habitat, double envergaduraAlas) {
        super(id, nombre, edad, peso, energia, habitat, envergaduraAlas);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + ": ¡Graa graa!");
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Pingüino";
    }

    @Override
    public Pinguino copia() {
        Pinguino p = new Pinguino(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getEnvergaduraAlas());
        p.setCantidadAlimentos(getCantidadAlimentos());
        return p;
    }

    @Override
    public void bucear() {
        if (consumirEnergia(18)){
            System.out.println(getNombre() + " bucea.");
        }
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
}
