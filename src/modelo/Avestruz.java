package modelo;
import contratos.*;

public class Avestruz extends Ave implements Caminante, Corredor{

    public Avestruz(int id, String nombre, int edad, double peso, int energia, String habitat, double envergaduraAlas) {
        super(id, nombre, edad, peso, energia, habitat, envergaduraAlas);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + ": ¡Bramido!");
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Avestruz";
    }

    @Override
    public Avestruz copia() {
        Avestruz a = new Avestruz(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getEnvergaduraAlas());
        a.setCantidadAlimentos(getCantidadAlimentos());
        return a;
    }

    @Override
    public void caminar() {
        if(consumirEnergia(5)){
            System.out.println(getNombre()+" Camina");
        }
    }

    @Override
    public void correr() {
        if(consumirEnergia(20)){
            System.out.println(getNombre()+" Corre");
        }
    }
}
