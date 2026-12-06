package modelo;
import contratos.*;

public class Buho extends Ave implements Volador, Caminante, Trepador{

    public Buho(int id, String nombre, int edad, double peso, int energia, String habitat, double envergaduraAlas) {
        super(id, nombre, edad, peso, energia, habitat, envergaduraAlas);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre()+": ¡Uhu uhu!");
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Búho";
    }

    @Override
    public Buho copia() {
        Buho b = new Buho(getId(), getNombre(), getEdad(),getPeso(),getEnergia(), getHabitat(), getEnvergaduraAlas());
        b.setCantidadAlimentos(getCantidadAlimentos());
        return b;
    }

    @Override
    public void caminar() {
        if(consumirEnergia(5)){
            System.out.println(getNombre()+": Camina");
        }
    }

    @Override
    public void trepar() {
        if(consumirEnergia(12)){
            System.out.println(getNombre()+": Trepa");
        }
    }

    @Override
    public void volar() {
        if(consumirEnergia(15)){
            System.out.println(getNombre()+": Vuela");
        }
    }
}
