package modelo;

public abstract class Ave extends Animal{
    private double envergaduraAlas;

    public Ave(int id, String nombre, int edad, double peso, int energia, String habitat, int cantidadAlimentos, double envergaduraAlas) {
        super(id, nombre, edad, peso, energia, habitat, cantidadAlimentos);
        setCantidadAlimentos(cantidadAlimentos);
    }

    public double getEnvergaduraAlas() {return envergaduraAlas;}

    public void setEnvergaduraAlas(double envergaduraAlas) {
        if (envergaduraAlas <= 0){
            throw new IllegalArgumentException("Envergadura alas debe ser mayor a cero");
        }
        this.envergaduraAlas = envergaduraAlas;
    }

    @Override
    public void mostrarInformación() {
        super.mostrarInformación();
        System.out.println("Envergadura alas: " + getEnvergaduraAlas());
    }

}
