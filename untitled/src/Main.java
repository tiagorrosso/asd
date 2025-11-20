import java.util.ArrayList;
import java.util.Scanner;
import java.util.InputMismatchException;

/*
 * CONTEXTO DEL SISTEMA:
 * Este sistema administra la flota de vehículos de una empresa de logística llamada "Logística Rápida S.A.".
 * Se encarga de gestionar autos de gerencia, motos de mensajería rápida y colectivos de traslado de personal.
 * Permite realizar operaciones CRUD, calcular costos de mantenimiento y filtrar la flota.
 */

// --- INTERFAZ (Requisito: Crear al menos una interfaz) ---
interface Mantenible {
    double calcularCostoMantenimiento();
}

// --- EXCEPCIÓN PERSONALIZADA (Requisito: Manejo de excepciones) ---
class PatenteInvalidaException extends Exception {
    public PatenteInvalidaException(String mensaje) {
        super(mensaje);
    }
}

// --- CLASE PADRE ABSTRACTA (Requisito: Clase Vehículo con atributos encapsulados) ---
abstract class Vehiculo implements Mantenible {
    private String marca;
    private int modelo; // Año
    private String patente;
    private int tipo; // 1: Auto, 2: Moto, 3: Colectivo
    private int kilometraje;

    // Constructor parametrizado
    public Vehiculo(String marca, int modelo, String patente, int tipo, int kilometraje) {
        this.marca = marca;
        this.modelo = modelo;
        this.patente = patente;
        this.tipo = tipo;
        this.kilometraje = kilometraje;
    }

    // Getters y Setters (Encapsulamiento)
    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }
    public int getModelo() { return modelo; }
    public void setModelo(int modelo) { this.modelo = modelo; }
    public String getPatente() { return patente; }

    public void setPatente(String patente) throws PatenteInvalidaException {
        if (patente.length() < 6 || !patente.toUpperCase().matches("[A-Z0-9]+")) {
            throw new PatenteInvalidaException("La patente debe tener al menos 6 caracteres alfanuméricos.");
        }
        this.patente = patente.toUpperCase();
    }

    public int getTipo() { return tipo; }
    public void setTipo(int tipo) { this.tipo = tipo; }
    public int getKilometraje() { return kilometraje; }
    public void setKilometraje(int kilometraje) { this.kilometraje = kilometraje; }

    // Requisito: Redefinir equals y hashCode basado en patente
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Vehiculo vehiculo = (Vehiculo) obj;
        return patente.equalsIgnoreCase(vehiculo.patente);
    }

    @Override
    public int hashCode() {
        return patente.toUpperCase().hashCode();
    }

    // Requisito: Sobrecargar un método
    public void mostrarDetalles() {
        System.out.printf("Patente: %s | Marca: %s | Modelo: %d%n", patente, marca, modelo);
    }

    public void mostrarDetalles(boolean completo) {
        if (completo) {
            System.out.printf(">> TIPO %d: %s %s (%d) - Patente: %s - KMS: %d - Mantenimiento: $%.2f%n",
                    tipo, marca, getClass().getSimpleName(), modelo, patente, kilometraje, calcularCostoMantenimiento());
        } else {
            mostrarDetalles();
        }
    }
}

// --- SUBCLASES (Requisito: Herencia y Sobreescritura) ---
class Auto extends Vehiculo {
    private int cantPuertas;

    public Auto(String marca, int modelo, String patente, int tipo, int kilometraje, int cantPuertas) {
        super(marca, modelo, patente, tipo, kilometraje);
        this.cantPuertas = cantPuertas;
    }

    @Override
    public double calcularCostoMantenimiento() {
        return getKilometraje() * 0.5 + (cantPuertas * 1000);
    }

    public int getCantPuertas() { return cantPuertas; }
}

class Moto extends Vehiculo {
    public Moto(String marca, int modelo, String patente, int tipo, int kilometraje) {
        super(marca, modelo, patente, tipo, kilometraje);
    }

    @Override
    public double calcularCostoMantenimiento() {
        return getKilometraje() * 0.3; // Más barato
    }
}

class Colectivo extends Vehiculo {
    private int cantAsientos;

    public Colectivo(String marca, int modelo, String patente, int tipo, int kilometraje, int cantAsientos) {
        super(marca, modelo, patente, tipo, kilometraje);
        this.cantAsientos = cantAsientos;
    }

    @Override
    public double calcularCostoMantenimiento() {
        return getKilometraje() * 1.5 + (cantAsientos * 500);
    }
}

// --- CLASE PRINCIPAL (Main) ---
public class Main {

    // Requisito: Variable global justificada (ArrayList principal)
    // Justificación: Se usa estática y global para acceder desde métodos auxiliares sin pasarla como parámetro constante.
    static ArrayList<Vehiculo> flota = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion = 0;

        // Precarga de datos para pruebas
        try {
            flota.add(new Auto("Ford", 2020, "AA123BB", 1, 50000, 4));
            flota.add(new Moto("Honda", 2022, "A001CC", 2, 15000));
            flota.add(new Colectivo("Mercedes", 2019, "ZZ999XX", 3, 120000, 40));
        } catch (Exception e) { System.out.println("Error en precarga."); }

        // Requisito: do-while, switch
        do {
            System.out.println("\n--- GESTIÓN DE FLOTA ---");
            System.out.println("1. Crear Vehículo");
            System.out.println("2. Mostrar Todos (Lambda forEach)");
            System.out.println("3. Buscar Vehículo (Recursivo)");
            System.out.println("4. Modificar Kilometraje (Paso por referencia)");
            System.out.println("5. Eliminar Vehículo");
            System.out.println("6. Filtrar por Mantenimiento Alto (Lambda filter)");
            System.out.println("0. Salir");
            System.out.print("Ingrese opción: ");

            try {
                opcion = sc.nextInt();
                sc.nextLine(); // Limpiar buffer

                switch (opcion) {
                    case 1: crearVehiculo(); break;
                    case 2: mostrarTodos(); break;
                    case 3: buscarMenu(); break;
                    case 4: modificarReferencia(); break;
                    case 5: eliminarVehiculo(); break;
                    case 6: filtrarCostosos(); break;
                    case 0: System.out.println("Saliendo..."); break;
                    default: System.out.println("Opción inválida.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Error: Debe ingresar un número entero.");
                sc.nextLine(); // Limpiar error
            } catch (Exception e) {
                System.out.println("Error inesperado: " + e.getMessage());
            } finally {
                System.out.println("Operación finalizada o cancelada."); // Requisito: finally
            }

        } while (opcion != 0);
    }

    // Requisito: Crear Vehículo (if/else if, try/catch)
    public static void crearVehiculo() {
        try {
            System.out.print("Tipo (1-Auto, 2-Moto, 3-Colectivo): ");
            int tipo = sc.nextInt(); sc.nextLine();

            System.out.print("Marca: ");
            String marca = sc.nextLine();

            System.out.print("Patente: ");
            String patente = sc.nextLine();

            // Validación simple con contains (Requisito String)
            if (patente.contains(" ")) {
                System.out.println("La patente no debe tener espacios.");
                return;
            }

            System.out.print("Modelo (Año): ");
            int modelo = sc.nextInt();

            System.out.print("Kilometraje: ");
            int kms = sc.nextInt();

            Vehiculo nuevo = null;

            if (tipo == 1) {
                System.out.print("Puertas: ");
                int puertas = sc.nextInt();
                nuevo = new Auto(marca, modelo, patente, tipo, kms, puertas);
            } else if (tipo == 2) {
                nuevo = new Moto(marca, modelo, patente, tipo, kms);
            } else if (tipo == 3) {
                System.out.print("Asientos: ");
                int asientos = sc.nextInt();
                nuevo = new Colectivo(marca, modelo, patente, tipo, kms, asientos);
            } else {
                System.out.println("Tipo inválido.");
                return;
            }

            // Validar patente duplicada (Requisito equals)
            boolean existe = false;
            for (Vehiculo v : flota) {
                if (v.equals(nuevo)) {
                    existe = true;
                    break; // Requisito: break
                }
            }

            if (existe) {
                System.out.println("Error: Ya existe un vehículo con esa patente.");
            } else {
                flota.add(nuevo);
                System.out.println("Vehículo creado con éxito.");
            }

        } catch (InputMismatchException e) {
            System.out.println("Error en tipos de datos.");
            sc.nextLine();
        } catch (Exception e) {
            System.out.println("Error al crear: " + e.getMessage());
        }
    }

    // Requisito: Lambda forEach
    public static void mostrarTodos() {
        if (flota.isEmpty()) {
            System.out.println("La flota está vacía.");
            return;
        }
        // Uso de lambda
        flota.forEach(v -> v.mostrarDetalles(true));
    }

    // Requisito: Función recursiva para buscar por patente
    public static Vehiculo buscarRecursivo(String patenteBuscada, int indice) {
        // Caso base: índice fuera de rango (no encontrado)
        if (indice >= flota.size()) {
            return null;
        }

        // Caso base: encontrado (Requisito equalsCaseIgnoreCase o similar)
        if (flota.get(indice).getPatente().equalsIgnoreCase(patenteBuscada)) {
            return flota.get(indice);
        }

        // Paso recursivo
        return buscarRecursivo(patenteBuscada, indice + 1);
    }

    public static void buscarMenu() {
        System.out.print("Ingrese patente a buscar: ");
        String pat = sc.nextLine();
        Vehiculo encontrado = buscarRecursivo(pat, 0);

        if (encontrado != null) {
            System.out.println("VEHÍCULO ENCONTRADO:");
            encontrado.mostrarDetalles(true);
        } else {
            System.out.println("No se encontró la patente.");
        }
    }

    // Requisito: Método que modifica objeto (Paso por referencia)
    // En Java los objetos se pasan por valor de la referencia, permitiendo modificar el contenido.
    public static void modificarKilometrajeReal(Vehiculo v, int nuevoKm) {
        v.setKilometraje(nuevoKm); // Esto afecta al objeto en el ArrayList
    }

    public static void modificarReferencia() {
        System.out.print("Ingrese patente para modificar KM: ");
        String pat = sc.nextLine();

        // Reutilizamos la búsqueda recursiva
        Vehiculo v = buscarRecursivo(pat, 0);

        if (v != null) {
            System.out.println("Kms actuales: " + v.getKilometraje());
            System.out.print("Nuevos Kms: ");
            int nuevo = sc.nextInt(); sc.nextLine();

            modificarKilometrajeReal(v, nuevo); // Llamada al método que demuestra paso por referencia
            System.out.println("Actualización completa.");
        } else {
            System.out.println("Vehículo no encontrado.");
        }
    }

    // Requisito: Lambda removeIf (Eliminar)
    public static void eliminarVehiculo() {
        System.out.print("Ingrese patente a eliminar: ");
        String pat = sc.nextLine();

        // removeIf devuelve true si eliminó algo
        boolean eliminado = flota.removeIf(v -> v.getPatente().equalsIgnoreCase(pat));

        if (eliminado) {
            System.out.println("Vehículo eliminado correctamente.");
        } else {
            System.out.println("No se encontró la patente.");
        }
    }

    // Requisito: Lambda filter / stream (extra para lucirse o cumplir requisito de lambdas)
    // Uso de bucle normal con continue para cumplir requisito de 'continue'
    public static void filtrarCostosos() {
        System.out.println("Vehículos con mantenimiento mayor a $10,000:");
        for (Vehiculo v : flota) {
            if (v.calcularCostoMantenimiento() <= 10000) {
                continue; // Requisito: continue
            }
            v.mostrarDetalles(true);
        }
    }
}