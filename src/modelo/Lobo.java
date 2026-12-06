package modelo;
import contratos.*;

public class Lobo extends Mamifero implements Caminante, Corredor{

    public Lobo(int id, String nombre, int edad, double peso, int energia, String habitat, String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitat, tipoPelaje);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + ": ¡Auuuu!");
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Lobo";
    }

    @Override
    public Lobo copia() {
        Lobo l = new Lobo(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getTipoPelaje());
        l.setCantidadAlimentos(getCantidadAlimentos());
        return l;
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
}
