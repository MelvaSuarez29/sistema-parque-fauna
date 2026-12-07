package modelo;
import contratos.*;

public class Perro extends Mamifero implements Caminante, Corredor {

    public Perro(int id, String nombre, int edad, double peso, int energia, String habitat, String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitat, tipoPelaje);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + ": ¡Guau guau!");
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Perro";
    }

    @Override
    public Perro copia() {
        Perro p = new Perro(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getTipoPelaje());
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
    public void correr() {
        if (consumirEnergia(20)){
            System.out.println(getNombre() + " corre.");
        }
    }
}
