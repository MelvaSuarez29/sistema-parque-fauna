package modelo;
import contratos.*;

public class Tiburon extends Pez implements Nadador, Buceador{

    public Tiburon(int id, String nombre, int edad, double peso, int energia, String habitat, String tipoAgua) {
        super(id, nombre, edad, peso, energia, habitat, tipoAgua);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + ": (silencio) ...");
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Tiburón";
    }

    @Override
    public Tiburon copia() {
        Tiburon t = new Tiburon(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getTipoAgua());
        t.setCantidadAlimentos(getCantidadAlimentos());
        return t;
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
