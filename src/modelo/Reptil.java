package modelo;

public abstract class Reptil extends Animal {
    private double temperaturaCorporal;

    public Reptil(int id, String nombre, int edad, double peso, int energia, String habitat, double temperaturaCorporal) {
        super(id, nombre, edad, peso, energia, habitat);
        setTemperaturaCorporal(temperaturaCorporal);
    }

    public double getTemperaturaCorporal() { return temperaturaCorporal; }

    public void setTemperaturaCorporal(double temperaturaCorporal) {
        if (temperaturaCorporal < -50 || temperaturaCorporal > 100)
            throw new IllegalArgumentException("La temperatura corporal no es válida.");
        this.temperaturaCorporal = temperaturaCorporal;
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("   Temperatura corporal: " + temperaturaCorporal);
    }
}
