package modelo;
import contratos.*;

public class TortugaTerrestre extends Reptil implements Caminante {

    public TortugaTerrestre(int id, String nombre, int edad, double peso, int energia, String habitat, double temperaturaCorporal) {
        super(id, nombre, edad, peso, energia, habitat, temperaturaCorporal);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + ": ...");
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Tortuga terrestre";
    }

    @Override
    public TortugaTerrestre copia() {
        TortugaTerrestre t = new TortugaTerrestre(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getTemperaturaCorporal());
        t.setCantidadAlimentos(getCantidadAlimentos());
        return t;
    }

    @Override
    public void caminar() {
        if (consumirEnergia(5)){
            System.out.println(getNombre() + " camina.");
        }
    }
}
