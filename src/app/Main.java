package app;

import contratos.*;
import modelo.*;
import servicios.ParqueFauna;
import java.util.*;

public class Main {
    private static Scanner sc = new Scanner(System.in);
    private static ParqueFauna pFauna = new ParqueFauna();

    public static void main(String[] args) {
        int opcion;
        do {
            mostrarMenu();
            opcion = leerInt("Opción: ");

            try {
                switch (opcion) {
                    case 1: registrarAnimal(); break;
                    case 2: mostrarAnimales(); break;
                    case 3: buscarPorId(); break;
                    case 4: buscarPorNombre(); break;
                    case 5: modificarAnimal(); break;
                    case 6: eliminarAnimal(); break;
                    case 7: escucharSonidos(); break;
                    case 8: clasificarPorTipo(); break;
                    case 9: clasificarPorCapacidad(); break;
                    case 10: ejecutarActividad(); break;
                    case 11: alimentarAnimal(); break;
                    case 12: descansarAnimal(); break;
                    case 13: duplicarAnimal(); break;
                    case 14: mostrarVariasCapacidades(); break;
                    case 15: pFauna.mostrarEstadisticas(); break;
                    case 0:
                        System.out.println("Seleccionó salir del Sistema de gestión de un parque de fauna");
                        System.out.println("Saliendo.....................................................");
                        break;
                    default:
                        System.out.println("Opción inválida. Regresando al menú.");
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Error de validación: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Error inesperado: " + e.getMessage());
            }
        } while (opcion != 0);
    }

    private static void mostrarMenu() {
        System.out.println("\n=========== SISTEMA PARQUE DE FAUNA ===========");
        System.out.println(" 1. Registrar animal");
        System.out.println(" 2. Mostrar todos los animales");
        System.out.println(" 3. Buscar animal por ID");
        System.out.println(" 4. Buscar animal por nombre");
        System.out.println(" 5. Modificar información de un animal");
        System.out.println(" 6. Eliminar animal");
        System.out.println(" 7. Escuchar sonidos");
        System.out.println(" 8. Clasificar animales por tipo");
        System.out.println(" 9. Clasificar animales por capacidad");
        System.out.println("10. Ejecutar actividad de un animal");
        System.out.println("11. Alimentar animal");
        System.out.println("12. Permitir descansar a un animal");
        System.out.println("13. Duplicar animal");
        System.out.println("14. Mostrar animales con varias capacidades");
        System.out.println("15. Mostrar estadísticas");
        System.out.println(" 0. Salir");
    }

    private static int leerInt(String m) {
        while (true) {
            try {
                System.out.print(m);
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Intente de nuevo.");
            }
        }
    }

    private static double leerDouble(String m) {
        while (true) {
            try {
                System.out.print(m);
                return Double.parseDouble(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Intente de nuevo.");
            }
        }
    }

    private static String leerString(String m) {
        System.out.print(m);
        return sc.nextLine().trim();
    }

    private static void registrarAnimal() {
        int tipo = seleccionarTipoAnimal();
        if (tipo == 0) return;

        try {
            int id = leerInt("ID: ");
            if (pFauna.existeId(id)) {
                System.out.println("ID existente. Registro rechazado.");
                return;
            }

            String nom = leerString("Nombre: ");
            if (nom.isEmpty()) {
                System.out.println("Registro rechazado: El nombre no puede estar vacío.");
                return;
            }

            int edad = leerInt("Edad: ");
            if (edad < 0) {
                System.out.println("Registro rechazado: La edad no puede ser negativa.");
                return;
            }

            double peso = leerDouble("Peso: ");
            if (peso <= 0) {
                System.out.println("Registro rechazado: El peso debe ser mayor que cero.");
                return;
            }

            int ener = leerInt("Energía (0-100): ");
            if (ener < 0 || ener > 100) {
                System.out.println("Registro rechazado: La energía debe estar entre 0 y 100.");
                return;
            }

            String hab = leerString("Hábitat: ");
            if (hab.isEmpty()) {
                System.out.println("Registro rechazado: El hábitat no puede estar vacío.");
                return;
            }

            Animal a = crearAnimal(tipo, id, nom, edad, peso, ener, hab);
            if (a != null) pFauna.registrar(a);

        } catch (Exception e) {
            System.out.println("Error inesperado: " + e.getMessage());
        }
    }

    private static int seleccionarTipoAnimal() {
        System.out.println("\n--- Tipos de animal ---");
        String[] tipos = {
                "1. Pato", "2. Águila", "3. Pingüino", "4. Tortuga terrestre", "5. Delfín",
                "6. Ganso", "7. Cisne", "8. Foca", "9. Elefante", "10. Murciélago",
                "11. Avestruz", "12. Tiburón", "13. Cocodrilo", "14. Hipopótamo", "15. Flamenco",
                "16. Perro", "17. Orca", "18. Pelícano", "19. Lobo", "20. Caballo",
                "21. Búho", "22. Mono", "23. Jaguar", "24. Guepardo", "25. Koala",
                "26. Nutria", "27. Pulpo"
        };
        for (String t : tipos) System.out.println("  " + t);
        System.out.println("  0. Cancelar");
        int t = leerInt("Seleccione tipo: ");
        if (t < 0 || t > 27) { System.out.println("Tipo inválido."); return 0; }
        return t;
    }

    private static Animal crearAnimal(int tipo, int id, String n, int e, double p, int en, String h) {
        switch (tipo) {
            case 1:  return new Pato(id,n,e,p,en,h, leerDouble("Envergadura alas: "));
            case 2:  return new Aguila(id,n,e,p,en,h, leerDouble("Envergadura alas: "));
            case 3:  return new Pinguino(id,n,e,p,en,h, leerDouble("Envergadura alas: "));
            case 4:  return new TortugaTerrestre(id,n,e,p,en,h, leerDouble("Temperatura corporal: "));
            case 5:  return new Delfin(id,n,e,p,en,h, leerString("Tipo pelaje: "));
            case 6:  return new Ganso(id,n,e,p,en,h, leerDouble("Envergadura alas: "));
            case 7:  return new Cisne(id,n,e,p,en,h, leerDouble("Envergadura alas: "));
            case 8:  return new Foca(id,n,e,p,en,h, leerString("Tipo pelaje: "));
            case 9:  return new Elefante(id,n,e,p,en,h, leerString("Tipo pelaje: "));
            case 10: return new Murcielago(id,n,e,p,en,h, leerString("Tipo pelaje: "));
            case 11: return new Avestruz(id,n,e,p,en,h, leerDouble("Envergadura alas: "));
            case 12: return new Tiburon(id,n,e,p,en,h, leerString("Tipo de agua: "));
            case 13: return new Cocodrilo(id,n,e,p,en,h, leerDouble("Temperatura corporal: "));
            case 14: return new Hipopotamo(id,n,e,p,en,h, leerString("Tipo pelaje: "));
            case 15: return new Flamenco(id,n,e,p,en,h, leerDouble("Envergadura alas: "));
            case 16: return new Perro(id,n,e,p,en,h, leerString("Tipo pelaje: "));
            case 17: return new Orca(id,n,e,p,en,h, leerString("Tipo pelaje: "));
            case 18: return new Pelicano(id,n,e,p,en,h, leerDouble("Envergadura alas: "));
            case 19: return new Lobo(id,n,e,p,en,h, leerString("Tipo pelaje: "));
            case 20: return new Caballo(id,n,e,p,en,h, leerString("Tipo pelaje: "));
            case 21: return new Buho(id,n,e,p,en,h, leerDouble("Envergadura alas: "));
            case 22: return new Mono(id,n,e,p,en,h, leerString("Tipo pelaje: "));
            case 23: return new Jaguar(id,n,e,p,en,h, leerString("Tipo pelaje: "));
            case 24: return new Guepardo(id,n,e,p,en,h, leerString("Tipo pelaje: "));
            case 25: return new Koala(id,n,e,p,en,h, leerString("Tipo pelaje: "));
            case 26: return new Nutria(id,n,e,p,en,h, leerString("Tipo pelaje: "));
            case 27: return new Pulpo(id,n,e,p,en,h, leerString("Tipo exoesqueleto: "));
            default: return null;
        }
    }

    private static void mostrarAnimales() {
        if (pFauna.getAnimales().isEmpty()) {
            System.out.println("No hay animales registrados.");
            return;
        }
        for (Animal a : pFauna.getAnimales()) {
            a.mostrarInformacion();
            System.out.println("-----------------------------------");
        }
    }

    private static void buscarPorId() {
        int id = leerInt("ID a buscar: ");
        Animal a = pFauna.buscarPorId(id);
        if (a == null) System.out.println("No existe animal con ID " + id);
        else a.mostrarInformacion();
    }

    private static void buscarPorNombre() {
        String nom = leerString("Nombre a buscar: ");
        List<Animal> res = pFauna.buscarPorNombre(nom);
        if (res.isEmpty()) System.out.println("No se encontraron animales con ese nombre.");
        else for (Animal a : res) a.mostrarInformacion();
    }

    private static void modificarAnimal() {
        int id = leerInt("ID a modificar: ");
        Animal a = pFauna.buscarPorId(id);
        if (a == null) { System.out.println("No existe."); return; }
        try {
            System.out.println("Deje vacío para conservar valor actual.");
            String s = leerString("Nuevo nombre (" + a.getNombre() + "): ");
            if (!s.isEmpty()) a.setNombre(s);
            s = leerString("Nueva edad (" + a.getEdad() + "): ");
            if (!s.isEmpty()) a.setEdad(Integer.parseInt(s));
            s = leerString("Nuevo peso (" + a.getPeso() + "): ");
            if (!s.isEmpty()) a.setPeso(Double.parseDouble(s));
            s = leerString("Nueva energía (" + a.getEnergia() + "): ");
            if (!s.isEmpty()) a.setEnergia(Integer.parseInt(s));
            s = leerString("Nuevo hábitat (" + a.getHabitat() + "): ");
            if (!s.isEmpty()) a.setHabitat(s);
            System.out.println("Modificación exitosa.");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void eliminarAnimal() {
        int id = leerInt("ID a eliminar: ");
        pFauna.eliminar(id);
    }

    private static void escucharSonidos() {
        if (pFauna.getAnimales().isEmpty()) { System.out.println("No hay animales."); return; }
        for (Animal a : pFauna.getAnimales()) a.emitirSonido();
    }

    private static void clasificarPorTipo() {
        Map<String, List<Animal>> map = new TreeMap<>();
        for (Animal a : pFauna.getAnimales()) {
            map.computeIfAbsent(a.obtenerCategoria(), k -> new ArrayList<>()).add(a);
        }
        if (map.isEmpty()) { System.out.println("No hay animales."); return; }
        for (Map.Entry<String, List<Animal>> e : map.entrySet()) {
            System.out.println("\nCategoría " + e.getKey() + ":");
            for (Animal a : e.getValue()) {
                System.out.println("  - " + a.getId() + " " + a.getNombre() + " (" + a.obtenerTipoAnimal() + ")");
            }
        }
    }

    private static void clasificarPorCapacidad() {
        System.out.println("\n--- Capacidades ---");
        System.out.println("1. Voladores\n2. Nadadores\n3. Caminantes\n4. Trepadores\n5. Corredores\n6. Buceadores\n0. Regresar");
        int op = leerInt("Opción: ");
        switch (op) {
            case 1: mostrarLista(pFauna.getVoladores()); break;
            case 2: mostrarLista(pFauna.getNadadores()); break;
            case 3: mostrarLista(pFauna.getCaminantes()); break;
            case 4: mostrarLista(pFauna.getTrepadores()); break;
            case 5: mostrarLista(pFauna.getCorredores()); break;
            case 6: mostrarLista(pFauna.getBuceadores()); break;
            case 0: break;
            default: System.out.println("Opción inválida.");
        }
    }

    private static void mostrarLista(List<?> lista) {
        if (lista.isEmpty()) { System.out.println("(lista vacía)"); return; }
        for (Object o : lista) ((Animal) o).mostrarInformacion();
    }

    private static void ejecutarActividad() {
        System.out.println("\n--- Actividades ---");
        System.out.println("1. Volar\n2. Nadar\n3. Caminar\n4. Trepar\n5. Correr\n6. Bucear\n0. Regresar");
        int op = leerInt("Opción: ");
        if (op == 0) return;
        if (op < 1 || op > 6) { System.out.println("Opción inválida."); return; }

        int id = leerInt("ID del animal: ");
        Animal a = pFauna.buscarPorId(id);
        if (a == null) { System.out.println("No existe animal."); return; }

        switch (op) {
            case 1: if (a instanceof Volador) ((Volador) a).volar(); else System.out.println("Capacidad no soportada: este animal no vuela."); break;
            case 2: if (a instanceof Nadador) ((Nadador) a).nadar(); else System.out.println("Capacidad no soportada: este animal no nada."); break;
            case 3: if (a instanceof Caminante) ((Caminante) a).caminar(); else System.out.println("Capacidad no soportada: este animal no camina."); break;
            case 4: if (a instanceof Trepador) ((Trepador) a).trepar(); else System.out.println("Capacidad no soportada: este animal no trepa."); break;
            case 5: if (a instanceof Corredor) ((Corredor) a).correr(); else System.out.println("Capacidad no soportada: este animal no corre."); break;
            case 6: if (a instanceof Buceador) ((Buceador) a).bucear(); else System.out.println("Capacidad no soportada: este animal no bucea."); break;
        }
    }

    private static void alimentarAnimal() {
        int id = leerInt("ID: ");
        Animal a = pFauna.buscarPorId(id);
        if (a == null) { System.out.println("No existe."); return; }
        System.out.println("1. Sin parámetros (+20)\n2. Con cantidad (+5 por unidad)");
        int op = leerInt("Opción: ");
        if (op == 1) a.alimentar();
        else if (op == 2) { int c = leerInt("Cantidad: "); a.alimentar(c); }
        else { System.out.println("Opción inválida."); return; }
        System.out.println("Energía actual: " + a.getEnergia());
    }

    private static void descansarAnimal() {
        int id = leerInt("ID: ");
        Animal a = pFauna.buscarPorId(id);
        if (a == null) { System.out.println("No existe."); return; }
        System.out.println("1. Sin parámetros (+10)\n2. Con minutos (+1 por minuto)");
        int op = leerInt("Opción: ");
        if (op == 1) a.descansar();
        else if (op == 2) { int m = leerInt("Minutos: "); a.descansar(m); }
        else { System.out.println("Opción inválida."); return; }
        System.out.println("Energía actual: " + a.getEnergia());
    }

    private static void duplicarAnimal() {
        int orig = leerInt("ID original: ");
        int nuevo = leerInt("Nuevo ID: ");
        pFauna.duplicar(orig, nuevo);
    }

    private static void mostrarVariasCapacidades() {
        System.out.println("\nAnimales con 2 o más capacidades:");
        boolean hay = false;
        for (Animal a : pFauna.getAnimales()) {
            if (pFauna.contarCapacidades(a) >= 2) {
                a.mostrarInformacion();
                System.out.println("-----------------------------------");
                hay = true;
            }
        }
        if (!hay) System.out.println("(ninguno)");
    }
}