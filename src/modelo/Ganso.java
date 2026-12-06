package modelo;
import contratos.*;

public class Ganso extends Ave implements Volador, Nadador,Caminante {

    public Ganso(int id, String nombre, int edad, double peso, int energia, String habitat, double envergaduraAlas) {
        super(id, nombre, edad, peso, energia, habitat, envergaduraAlas);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre()+": ¡Honk!");
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Ganso";
    }

    @Override
    public Ganso copia() {
        Ganso g = new Ganso(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getEnvergaduraAlas());
        g.setCantidadAlimentos(getCantidadAlimentos());
        return g;
    }

    @Override
    public void caminar() {
        if(consumirEnergia(5)){
            System.out.println(getNombre()+" camina");
        }
    }

    @Override
    public void nadar() {
        if(consumirEnergia(10)){
            System.out.println(getNombre()+" nada");
        }
    }

    @Override
    public void volar() {
        if(consumirEnergia(15)){
            System.out.println(getNombre()+" Vuela");
        }
    }


}
