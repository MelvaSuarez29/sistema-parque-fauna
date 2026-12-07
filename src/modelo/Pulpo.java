package modelo;
import contratos.*;

public class Pulpo extends Invertebrado implements Nadador, Buceador {

    public Pulpo(int id, String nombre, int edad, double peso, int energia, String habitat, String tipoExoesqueleto) {
        super(id, nombre, edad, peso, energia, habitat, tipoExoesqueleto);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + ": (silencio) ...");
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Pulpo";
    }

    @Override
    public Pulpo copia() {
        Pulpo p = new Pulpo(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getTipoExoesqueleto());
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
    public void nadar() {
        if (consumirEnergia(10)){
            System.out.println(getNombre() + " nada.");
        }
    }


}
