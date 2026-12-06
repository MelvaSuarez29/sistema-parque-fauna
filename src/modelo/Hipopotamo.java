package modelo;
import contratos.*;

public class Hipopotamo extends Mamifero implements Nadador, Caminante {

    public Hipopotamo(int id, String nombre, int edad, double peso, int energia, String habitat, String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitat, tipoPelaje);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre()+": ¡Gruñido grave!");
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Hipopótamo";
    }

    @Override
    public Hipopotamo copia() {
        Hipopotamo p = new Hipopotamo(getId(), getNombre(),getEdad(),getPeso(),getEnergia(),getHabitat(),getTipoPelaje());
        p.setCantidadAlimentos(getCantidadAlimentos());
        return p;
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
}
