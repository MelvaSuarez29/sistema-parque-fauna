package servicios;

import contratos.*;
import modelo.Animal;

import java.util.*;

public class ParqueFauna {

    private ArrayList<Animal> animales = new ArrayList<>();
    private HashMap<Integer, Animal> animalesPorId = new HashMap<>();
    private ArrayList<Volador> voladores = new ArrayList<>();
    private ArrayList<Nadador> nadadores = new ArrayList<>();
    private ArrayList<Caminante> caminantes = new ArrayList<>();
    private ArrayList<Trepador> trepadores = new ArrayList<>();
    private ArrayList<Corredor> corredores = new ArrayList<>();
    private ArrayList<Buceador> buceadores = new ArrayList<>();

    public boolean existeId(int id){
        return animalesPorId.containsKey(id);
    }
    public void registrar(Animal a){
        if(existeId(a.getId())){
            System.out.println("Error: Ya existe un Animal ingresado con ID: "+a.getId());
            return;
        }
        animales.add(a);
        animalesPorId.put(a.getId(), a);
        clasificar(a);
        System.out.println("Registro exitoso: "+a.obtenerTipoAnimal()+" "+a.getNombre()+" ");
    }
    public void eliminar(int id){
        Animal a = animalesPorId.get(id);
        if(a == null){
            System.out.println("Error: No existe un Animal ingresado con ID: "+a.getId());
            return;
        }
        animales.remove(a);
        animalesPorId.remove(a.getId());
        clasificar(a);
        System.out.println("Animal eliminado del sistema correctamente");
    }
    public Animal buscarPorId(int id){
        return animalesPorId.get(id);
    }
    public List<Animal> buscarPoNombre(String nombre){
        List<Animal> lista = new ArrayList<>();
        for(Animal a : animales){
            if(a.getNombre().equals(nombre)){
                lista.add(a);
            }
        }
        return lista;
    }
    public void duplicar(int id, int id2){
        Animal a = animalesPorId.get(id);
        if(a == null){
            System.out.println("Error: No existe un Animal ingresado con ID: "+id);
            return;
        }
        if(existeId(id2)){
            System.out.println("Error: Ya existe un Animal ingresado con ID: "+id);
            return;
        }
        Animal duplicadoAnim = a.copia();
        duplicadoAnim.setId(id2);
        registrar(duplicadoAnim);
    }
    private void clasificar(Animal a){
        if(a instanceof Volador){ voladores.add((Volador)a); }
        if(a instanceof Nadador){ nadadores.add((Nadador)a); }
        if(a instanceof Caminante){ caminantes.add((Caminante)a); }
        if(a instanceof Trepador){ trepadores.add((Trepador)a); }
        if(a instanceof Corredor){ corredores.add((Corredor)a); }
        if(a instanceof Buceador){ buceadores.add((Buceador)a); }
    }
    private void desclasificar(Animal a) {
        if (a instanceof Volador) voladores.remove((Volador) a);
        if (a instanceof Nadador) nadadores.remove((Nadador) a);
        if (a instanceof Caminante) caminantes.remove((Caminante) a);
        if (a instanceof Trepador) trepadores.remove((Trepador) a);
        if (a instanceof Corredor) corredores.remove((Corredor) a);
        if (a instanceof Buceador) buceadores.remove((Buceador) a);
    }

    public int contarCapacidades(Animal a) {
        int c = 0;
        if (a instanceof Volador) c++;
        if (a instanceof Nadador) c++;
        if (a instanceof Caminante) c++;
        if (a instanceof Trepador) c++;
        if (a instanceof Corredor) c++;
        if (a instanceof Buceador) c++;
        return c;
    }

    public ArrayList<Animal> getAnimales() { return animales; }
    public ArrayList<Volador> getVoladores() { return voladores; }
    public ArrayList<Nadador> getNadadores() { return nadadores; }
    public ArrayList<Caminante> getCaminantes() { return caminantes; }
    public ArrayList<Trepador> getTrepadores() { return trepadores; }
    public ArrayList<Corredor> getCorredores() { return corredores; }
    public ArrayList<Buceador> getBuceadores() { return buceadores; }

    public void mostrarEstadisticas(){
        System.out.println("\n=========== ESTADÍSTICAS ===========");
        if(animales.isEmpty()){
            System.out.println("Total de animales: 0 ");
            System.out.println("No hay promedios la Lista está vacía ");
            return;
        }

        System.out.println("Total de animales: " + animales.size());
        Map<String, Integer> porTipo = new TreeMap<>();
        for (Animal a : animales) {
            porTipo.put(a.obtenerTipoAnimal(), porTipo.getOrDefault(a.obtenerTipoAnimal(), 0) + 1);
        }

        System.out.println("\nPor tipo de especie");
        for (Map.Entry<String, Integer> e : porTipo.entrySet()) {
            System.out.println("  " + e.getKey() + ": " + e.getValue());
        }

        Map<String, Integer> porCat = new TreeMap<>();
        for (Animal a : animales) {
            porCat.put(a.obtenerCategoria(), porCat.getOrDefault(a.obtenerCategoria(), 0) + 1);
        }

        System.out.println("\nPor categoría:");
        for (Map.Entry<String, Integer> e : porCat.entrySet()) {
            System.out.println("  " + e.getKey() + ": " + e.getValue());
        }

        System.out.println("\nPor capacidad:");
        System.out.println("  Voladores:  " + voladores.size());
        System.out.println("  Nadadores:  " + nadadores.size());
        System.out.println("  Caminantes: " + caminantes.size());
        System.out.println("  Trepadores: " + trepadores.size());
        System.out.println("  Corredores: " + corredores.size());
        System.out.println("  Buceadores: " + buceadores.size());

        int n1 = 0, n2 = 0, n3 = 0;
        for (Animal a : animales) {
            int c = contarCapacidades(a);
            if (c == 1) n1++;
            else if (c == 2) n2++;
            else if (c >= 3) n3++;
        }

        System.out.println("\nCon 1 capacidad: " + n1);
        System.out.println("Con 2 capacidades: " + n2);
        System.out.println("Con 3+ capacidades: " + n3);

        double sE = 0, sP = 0, sEn = 0;
        for (Animal a : animales) {
            sE += a.getEdad();
            sP += a.getPeso();
            sEn += a.getEnergia();
        }
        int n = animales.size();
        System.out.printf("\nPromedio edad: %.2f\n", sE / n);
        System.out.printf("Promedio peso: %.2f\n", sP / n);
        System.out.printf("Promedio energía: %.2f\n", sEn / n);

        Animal mayorPeso = animales.get(0), mayorEdad = animales.get(0);
        for (Animal a : animales) {
            if (a.getPeso() > mayorPeso.getPeso()) mayorPeso = a;
            if (a.getEdad() > mayorEdad.getEdad()) mayorEdad = a;
        }
        System.out.println("\nAnimal de mayor peso: " + mayorPeso.getNombre() + " (" + mayorPeso.getPeso() + " kg)");
        System.out.println("Animal de mayor edad: " + mayorEdad.getNombre() + " (" + mayorEdad.getEdad() + " años)");

        System.out.println("\nAnimales con energía < 20:");
        boolean hay = false;
        for (Animal a : animales) {
            if (a.getEnergia() < 20) {
                System.out.println("  ID " + a.getId() + " - " + a.getNombre() + " (" + a.getEnergia() + ")");
                hay = true;
            }
        }
        if (!hay) System.out.println("  No hay ningun animal");

        int totalAli = 0;
        for (Animal a : animales) {
            totalAli += a.getCantidadAlimentos();
        }
        System.out.println("\nTotal de alimentaciones: " + totalAli);
    }
}
