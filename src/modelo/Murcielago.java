package modelo;
import contratos.*;

public class Murcielago extends Mamifero implements Volador, Caminante, Trepador {

    public Murcielago(int id, String nombre, int edad, double peso, int energia, String habitat, String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitat, tipoPelaje);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + ": ¡Chillido!");
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Murciélago";
    }

    @Override
    public Murcielago copia() {
        Murcielago m = new Murcielago(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getTipoPelaje());
        m.setCantidadAlimentos(getCantidadAlimentos());
        return m;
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

    @Override
    public void volar() {
        if (consumirEnergia(15)){
            System.out.println(getNombre() + " vuela.");
        }
    }
}
