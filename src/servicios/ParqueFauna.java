package servicios;

import contratos.*;
import modelo.*;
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

    public boolean existeId(int id) {
        return animalesPorId.containsKey(id);
    }

    public void registrar(Animal a) {
        if (existeId(a.getId())) {
            System.out.println("Error: Ya existe un animal con el ID " + a.getId());
            return;
        }
        animales.add(a);
        animalesPorId.put(a.getId(), a);
        clasificar(a);
        System.out.println("Registro exitoso: " + a.obtenerTipoAnimal() + " '" + a.getNombre() + "'");
    }

    public void eliminar(int id) {
        Animal a = animalesPorId.get(id);
        if (a == null) {
            System.out.println("No existe animal con ID " + id);
            return;
        }
        animales.remove(a);
        animalesPorId.remove(id);
        desclasificar(a);
        System.out.println("Animal eliminado correctamente.");
    }

    public Animal buscarPorId(int id) {
        return animalesPorId.get(id);
    }

    public List<Animal> buscarPorNombre(String nombre) {
        List<Animal> res = new ArrayList<>();
        for (Animal a : animales) {
            if (a.getNombre().equalsIgnoreCase(nombre)) {
                res.add(a);
            }
        }
        return res;
    }

    public void duplicar(int idOriginal, int nuevoId) {
        Animal orig = animalesPorId.get(idOriginal);
        if (orig == null) {
            System.out.println("No existe el animal original.");
            return;
        }
        if (existeId(nuevoId)) {
            System.out.println("El nuevo ID ya está en uso.");
            return;
        }
        Animal copia = orig.copia();
        copia.setId(nuevoId);
        registrar(copia);
    }

    private void clasificar(Animal a) {
        if (a instanceof Volador)   voladores.add((Volador) a);
        if (a instanceof Nadador)   nadadores.add((Nadador) a);
        if (a instanceof Caminante) caminantes.add((Caminante) a);
        if (a instanceof Trepador)  trepadores.add((Trepador) a);
        if (a instanceof Corredor)  corredores.add((Corredor) a);
        if (a instanceof Buceador)  buceadores.add((Buceador) a);
    }

    private void desclasificar(Animal a) {
        if (a instanceof Volador)   voladores.remove((Volador) a);
        if (a instanceof Nadador)   nadadores.remove((Nadador) a);
        if (a instanceof Caminante) caminantes.remove((Caminante) a);
        if (a instanceof Trepador)  trepadores.remove((Trepador) a);
        if (a instanceof Corredor)  corredores.remove((Corredor) a);
        if (a instanceof Buceador)  buceadores.remove((Buceador) a);
    }

    public int contarCapacidades(Animal a) {
        int c = 0;
        if (a instanceof Volador)   c++;
        if (a instanceof Nadador)   c++;
        if (a instanceof Caminante) c++;
        if (a instanceof Trepador)  c++;
        if (a instanceof Corredor)  c++;
        if (a instanceof Buceador)  c++;
        return c;
    }

    // Getters
    public ArrayList<Animal> getAnimales() { return animales; }
    public ArrayList<Volador> getVoladores() { return voladores; }
    public ArrayList<Nadador> getNadadores() { return nadadores; }
    public ArrayList<Caminante> getCaminantes() { return caminantes; }
    public ArrayList<Trepador> getTrepadores() { return trepadores; }
    public ArrayList<Corredor> getCorredores() { return corredores; }
    public ArrayList<Buceador> getBuceadores() { return buceadores; }

    public void mostrarEstadisticas() {
        System.out.println("\n===== ESTADÍSTICAS =====");
        if (animales.isEmpty()) {
            System.out.println("Total de animales: 0");
            System.out.println("No hay promedios (lista vacía).");
            return;
        }

        System.out.println("Total de animales: " + animales.size());

        Map<String, Integer> porTipo = new TreeMap<>();
        for (Animal a : animales) {
            porTipo.put(a.obtenerTipoAnimal(), porTipo.getOrDefault(a.obtenerTipoAnimal(), 0) + 1);
        }
        System.out.println("\nPor tipo (especie):");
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

        int una = 0, dos = 0, tres = 0;
        for (Animal a : animales) {
            int c = contarCapacidades(a);
            if (c == 1) una++;
            else if (c == 2) dos++;
            else if (c >= 3) tres++;
        }
        System.out.println("\nCon 1 capacidad: " + una);
        System.out.println("Con 2 capacidades: " + dos);
        System.out.println("Con 3+ capacidades: " + tres);

        double sumaEdad = 0, sumaPeso = 0, sumaEnergia = 0;
        for (Animal a : animales) {
            sumaEdad += a.getEdad();
            sumaPeso += a.getPeso();
            sumaEnergia += a.getEnergia();
        }
        int n = animales.size();
        System.out.printf("\nPromedio edad: %.2f\n", sumaEdad / n);
        System.out.printf("Promedio peso: %.2f\n", sumaPeso / n);
        System.out.printf("Promedio energía: %.2f\n", sumaEnergia / n);

        Animal mayorPeso = animales.get(0);
        Animal mayorEdad = animales.get(0);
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
        if (!hay) System.out.println("  (ninguno)");

        int totalAli = 0;
        for (Animal a : animales) {
            totalAli += a.getCantidadAlimentos();
        }
        System.out.println("\nTotal de alimentaciones: " + totalAli);
    }
}