package modelo;
import contratos.*;

public class Flamenco extends Ave implements Volador,Caminante {

    public Flamenco(int id, String nombre, int edad, double peso, int energia, String habitat, double envergaduraAlas) {
        super(id, nombre, edad, peso, energia, habitat, envergaduraAlas);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre()+": ¡Graznido!");
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Flamenco";
    }

    @Override
    public Flamenco copia() {
        Flamenco f = new Flamenco(getId(), getNombre(), getEdad(),getPeso(),getEnergia(), getHabitat(), getEnvergaduraAlas());
        f.setCantidadAlimentos(getCantidadAlimentos());
        return f;
    }

    @Override
    public void caminar() {
        if(consumirEnergia(5)){
            System.out.println(getNombre()+": Camina");
        }
    }
    @Override
    public void volar() {
        if(consumirEnergia(15)){
            System.out.println(getNombre()+": Vuela");
        }
    }
}
