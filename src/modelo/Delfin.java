package modelo;
import contratos.Buceador;
import contratos.Nadador;

public class Delfin extends  Mamifero implements Nadador, Buceador {

    public Delfin(int id, String nombre, int edad, double peso, int energia, String habitat, String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitat, tipoPelaje);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre()+": ¡Chirridos!");
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Delfín";
    }

    @Override
    public Delfin copia() {
        Delfin d = new Delfin(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getTipoPelaje());
        d.setCantidadAlimentos(getCantidadAlimentos());
        return d;
    }

    @Override
    public void bucear() {
        if(consumirEnergia(18)){
            System.out.println(getNombre()+": Bucea");
        }
    }

    @Override
    public void nadar() {
        if(consumirEnergia(10)){
            System.out.println(getNombre()+": Nada");
        }
    }
}
