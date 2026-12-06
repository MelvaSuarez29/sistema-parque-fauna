package modelo;

import contratos.*;

public class Foca extends Mamifero implements Nadador, Caminante, Buceador {

    public Foca(int id, String nombre, int edad, double peso, int energia, String habitat, String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitat, tipoPelaje);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre()+": ¡Auu auu!");
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Foca";
    }

    @Override
    public Foca copia() {
        Foca f = new Foca(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getTipoPelaje());
        f.setCantidadAlimentos(getCantidadAlimentos());
        return f;
    }

    @Override
    public void bucear() {
        if(consumirEnergia(18)){
            System.out.println(getNombre()+" bucea");
        }
    }

    @Override
    public void caminar() {
        if(consumirEnergia(15)){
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
