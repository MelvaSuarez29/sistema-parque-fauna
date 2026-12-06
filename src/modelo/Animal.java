package modelo;

import jdk.jfr.Percentage;

public abstract class Animal {
    private int id;
    private String nombre;
    private int edad;
    private double peso;
    private int energia;
    private String habitat;
    private int cantidadAlimentos;

    public Animal(int id, String nombre, int edad, double peso, int energia, String habitat, int cantidadAlimentos) {
        setId(id);
        setNombre(nombre);
        setEdad(edad);
        setPeso(peso);
        setEnergia(energia);
        setHabitat(habitat);
        this.cantidadAlimentos = 0;
    }

    public int getId() {return id;}
    public String getNombre() {return nombre;}
    public int getEdad() {return edad;}
    public double getPeso() {return peso;}
    public int getEnergia() {return energia;}
    public String getHabitat() {return habitat;}
    public int getCantidadAlimentos() {return cantidadAlimentos;}

    public void setId(int id) {
        if(id <= 0){throw new IllegalArgumentException("El ID debe ser positivo");}
        this.id = id;
    }

    public void setNombre(String nombre) {
        if(nombre == null || nombre.trim().isEmpty()){throw new IllegalArgumentException("El nombre no puede estar vacio ");}
        this.nombre = nombre.trim();
    }

    public void setEdad(int edad) {
        if(edad <= 0){throw new IllegalArgumentException("El edad debe ser mayor que cero");}
        this.edad = edad;
    }

    public void setPeso(double peso) {
        if(peso <= 0){throw new IllegalArgumentException("El peso debe ser mayor que cero");}
        this.peso = peso;
    }

    public void setEnergia(int energia) {
        if (energia < 0){ energia = 0;}
        if (energia > 100){ energia = 100;}
        this.energia = energia;
    }

    public void setHabitat(String habitat) {
        if(habitat == null || habitat.trim().isEmpty()){
            throw new IllegalArgumentException("El habitad no puede estar vacio");
        }
        this.habitat = habitat.trim();
    }

    public void setCantidadAlimentos(int cantidadAlimentos) {
        if (cantidadAlimentos < 0){throw new IllegalArgumentException("La cantidad de alimento no puede ser negativo");}
        this.cantidadAlimentos = cantidadAlimentos;
    }

    public abstract void emitirSonido();
    public abstract String obtenerTipoAnimal();
    public abstract Animal copia();

    public String obtenerCategoria(){
        if(this instanceof Mamifero){return "Mamifero";}
        if(this instanceof Ave){return "Ave";}
        if(this instanceof Reptil){return "Reptil";}
        if(this instanceof Pez){return "Pez";}
        if(this instanceof Invertebrado){return "Invertebrado";}
        return "Desconocido";
    }

    public void descansar(){setCantidadAlimentos(energia + 10);}

    public void descansar(int minutos){
        if(minutos < 0){
            System.out.println("Los minutos no puede ser negativo"); return;
        }
        setEnergia(energia + minutos);
    }

    public void alimentar(){
        setEnergia(energia + 20);
        cantidadAlimentos++;
    }

    public void alimentar (int cantidad){
        if(cantidad <= 0){
            System.out.println("El cantidad debe ser mayor que cero"); return;
        }
        setEnergia(energia + 5 * cantidad);
        cantidadAlimentos++;
    }
    protected boolean consumirEnergia(int consumo) {
        if (energia < consumo) {
            System.out.println(nombre + " : energía insuficiente.");
            System.out.println("Requiere " + consumo + " tiene " + energia);
            return false;
        }
        setEnergia(energia - consumo);
        return true;
    }
    public void mostrarInformación(){
        System.out.println("                   ANIMAL               ");
        System.out.println("ID: " + id);
        System.out.println("Tipo: " + obtenerTipoAnimal());
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("Peso: " + peso);
        System.out.println("Energia: " + energia);
        System.out.println("Habitat: " + habitat);
        System.out.println("Cantidad alimentos: " + cantidadAlimentos);
    }
}
