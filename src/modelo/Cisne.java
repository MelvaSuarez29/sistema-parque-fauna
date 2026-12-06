package modelo;
import contratos.*;

public class Cisne extends Ave implements Volador, Nadador, Caminante {

    public Cisne(int id, String nombre, int edad, double peso, int energia, String habitat, double envergaduraAlas) {
        super(id, nombre, edad, peso, energia, habitat, envergaduraAlas);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre()+ ": ¡Graznido!");
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Cisne";
    }

    @Override
    public Cisne copia() {
        Cisne c = new Cisne(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getEnvergaduraAlas());
        c.setCantidadAlimentos(getCantidadAlimentos());
        return c;
    }

    @Override
    public void caminar() {
        if(consumirEnergia(5)){
            System.out.println(getNombre()+ ": Camina");
        }
    }

    @Override
    public void nadar() {
        if(consumirEnergia(10)){
            System.out.println(getNombre()+": Nada");
        }
    }

    @Override
    public void volar() {
        if(consumirEnergia(15)){
            System.out.println(getNombre()+": Vuela");
        }
    }
}
