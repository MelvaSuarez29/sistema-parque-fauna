package modelo;

public abstract class Reptil extends Animal {
    private double temperaturaCorporal;

    public Reptil(int id, String nombre, int edad, double peso, int energia, String habitat, int cantidadAlimentos, double temperaturaCorporal) {
        super(id, nombre, edad, peso, energia, habitat, cantidadAlimentos);
        this.temperaturaCorporal = temperaturaCorporal;
    }

    public double getTemperaturaCorporal() {return temperaturaCorporal;}

    public void setTemperaturaCorporal(double temperaturaCorporal) {
        if (temperaturaCorporal < -50 || temperaturaCorporal > 100) {
            throw new IllegalArgumentException("La temperatura corporal no es válida");
        }
        this.temperaturaCorporal = temperaturaCorporal;
    }

    @Override
    public void mostrarInformación() {
        super.mostrarInformación();
        System.out.println("Temperatura Corporal: " + temperaturaCorporal);
    }
}
