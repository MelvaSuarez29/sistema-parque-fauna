package modelo;
import contratos.*;

public class Orca  extends Mamifero implements Nadador, Buceador {
    public Orca(int id, String nombre, int edad, double peso, int energia, String habitat, String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitat, tipoPelaje);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + ": ¡Silbidos!");
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Orca";
    }

    @Override
    public Orca copia() {
        Orca o = new Orca(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getTipoPelaje());
        o.setCantidadAlimentos(getCantidadAlimentos());
        return o;
    }

    @Override
    public void bucear() {
        if (consumirEnergia(18)){
            System.out.println(getNombre() + " bucea.");
        }
    }

    @Override
    public void nadar() {
        if (consumirEnergia(10)){
            System.out.println(getNombre() + " nada.");
        }
    }
}
