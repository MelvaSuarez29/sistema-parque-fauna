package modelo;
import contratos.*;

public class Mono extends Mamifero implements Caminante, Trepador{

    public Mono(int id, String nombre, int edad, double peso, int energia, String habitat, String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitat, tipoPelaje);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre()+": ¡Chillidos!");
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Mono";
    }

    @Override
    public Mono copia() {
        Mono m = new Mono(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getTipoPelaje());
        m.setCantidadAlimentos(getCantidadAlimentos());
        return m;
    }

    @Override
    public void caminar() {
        if(consumirEnergia(5)){
            System.out.println(getNombre() + " camina.");
        }
    }

    @Override
    public void trepar() {
        if (consumirEnergia(12)){
            System.out.println(getNombre() + " trepa.");
        }
    }
}
