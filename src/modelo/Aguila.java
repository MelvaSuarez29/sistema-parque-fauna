package modelo;
import contratos.*;

public class Aguila extends Ave implements Volador, Caminante {
    public Aguila(int id, String nombre, int edad, double peso, int energia, String habitat, double envergaduraAlas) {
        super(id, nombre, edad, peso, energia, habitat, envergaduraAlas);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + ": ¡Grazna!");
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Ágila";
    }

    @Override
    public Aguila copia() {
        Aguila a = new Aguila(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getEnvergaduraAlas());
        a.setCantidadAlimentos(getCantidadAlimentos());
        return a;
    }

    @Override
    public void caminar() {
        if(consumirEnergia(5)){
            System.out.println(getNombre()+ ": Camina");
        }
    }

    @Override
    public void volar() {
        if(consumirEnergia(15)){
            System.out.println(getNombre() + ": Vuela");
        }
    }
}
