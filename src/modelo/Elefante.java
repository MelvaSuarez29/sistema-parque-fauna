package modelo;
import contratos.Caminante;

public class Elefante extends Mamifero implements Caminante {

    public Elefante(int id, String nombre, int edad, double peso, int energia, String habitat, String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitat, tipoPelaje);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre()+": ¡Pruuummm!");
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Elefante";
    }

    @Override
    public Elefante copia() {
        Elefante e = new Elefante(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getTipoPelaje());
        e.setCantidadAlimentos(getCantidadAlimentos());
        return e;
    }

    @Override
    public void caminar() {
        if(consumirEnergia(5)){
            System.out.println(getNombre()+" camina");
        }
    }

}

