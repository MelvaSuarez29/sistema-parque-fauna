package modelo;

import contratos.*;

public class Guepardo extends Mamifero implements Caminante, Corredor {

    public Guepardo(int id, String nombre, int edad, double peso, int energia, String habitat, String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitat, tipoPelaje);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre()+": ¡Ronroneo!");
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Guepardo";
    }

    @Override
    public Guepardo copia() {
        Guepardo g = new Guepardo(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getTipoPelaje());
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
    public void correr() {
        if(consumirEnergia(20)){
            System.out.println(getNombre()+" corre");
        }
    }


}
