package modelo;
import contratos.*;

public class Koala extends Mamifero implements Caminante, Trepador{

    public Koala(int id, String nombre, int edad, double peso, int energia, String habitat, String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitat, tipoPelaje);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + ": ¡Gruñido suave!");
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Koala";
    }

    @Override
    public Koala copia() {
        Koala k = new Koala(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getTipoPelaje());
        k.setCantidadAlimentos(getCantidadAlimentos());
        return k;
    }

    @Override
    public void caminar() {
        if (consumirEnergia(5)){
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
