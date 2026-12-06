package modelo;

public abstract class Invertebrado extends Animal {
    private String tipoExoesqueleto;

    public Invertebrado(int id, String nombre, int edad, double peso, int energia, String habitat, int cantidadAlimentos, String tipoExoesqueleto) {
        super(id, nombre, edad, peso, energia, habitat, cantidadAlimentos);
        this.tipoExoesqueleto = tipoExoesqueleto;
    }

    public String getTipoExoesqueleto() {return tipoExoesqueleto;}

    public void setTipoExoesqueleto(String tipoExoesqueleto) {
        if(tipoExoesqueleto == null || tipoExoesqueleto.trim().isEmpty()) {
            throw new IllegalArgumentException("El tipo de exoesqueleto no puede estar vacio.");
        }
        this.tipoExoesqueleto = tipoExoesqueleto.trim();
    }

    @Override
    public void mostrarInformación() {
        super.mostrarInformación();
        System.out.println("Tipo exoesqueleto: " + tipoExoesqueleto);
    }
}
