package modelo;
import contratos.*;

public class Nutria extends Mamifero implements Nadador, Caminante, Buceador{

    public Nutria(int id, String nombre, int edad, double peso, int energia, String habitat, String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitat, tipoPelaje);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + ": ¡Chillido!");
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Nutria";
    }

    @Override
    public Nutria copia() {
        Nutria n = new Nutria(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getTipoPelaje());
        n.setCantidadAlimentos(getCantidadAlimentos());
        return n;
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
