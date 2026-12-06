package modelo;
import contratos.*;

public class Caballo extends Mamifero implements Caminante, Corredor {

    public Caballo(int id, String nombre, int edad, double peso, int energia, String habitat, String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitat, tipoPelaje);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre()+": ¡Relincho!");
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Caballo";
    }

    @Override
    public Caballo copia() {
        Caballo c = new Caballo(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getTipoPelaje());
        c.setCantidadAlimentos(getCantidadAlimentos());
        return c;
    }

    @Override
    public void caminar() {
        if(consumirEnergia(5)){
            System.out.println(getNombre()+": Camina");
        }
    }

    @Override
    public void correr() {
        if(consumirEnergia(20)){
            System.out.println(getNombre()+": Corre");
        }
    }
}
