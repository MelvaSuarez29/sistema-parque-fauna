package modelo;
import contratos.*;

public class Jaguar extends Mamifero implements Nadador, Caminante, Trepador, Corredor{

    public Jaguar(int id, String nombre, int edad, double peso, int energia, String habitat, String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitat, tipoPelaje);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + ": ¡Rugido!");
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Jaguar";
    }

    @Override
    public Jaguar copia() {
        Jaguar j = new Jaguar(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getTipoPelaje());
        j.setCantidadAlimentos(getCantidadAlimentos());
        return j;
    }

    @Override
    public void caminar() {
        if (consumirEnergia(5)){
            System.out.println(getNombre() + " camina.");
        }
    }

    @Override
    public void correr() {
        if (consumirEnergia(20)){
            System.out.println(getNombre() + " corre.");
        }
    }

    @Override
    public void nadar() {
        if (consumirEnergia(10)){
            System.out.println(getNombre() + " nada.");
        }
    }

    @Override
    public void trepar() {
        if (consumirEnergia(12)){
            System.out.println(getNombre() + " trepa.");
        }
    }
}
