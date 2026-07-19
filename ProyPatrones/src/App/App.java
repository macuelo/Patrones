package App;

import algoritmos.AlgoritmoDeRuta;
import algoritmos.AStarStrategy;
import algoritmos.DijkstraStrategy;
import modelo.Ruta;
import persistencia.AdaptadorMapaCSV;
import servicios.PlanificadorFacade;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // DIP: Inyectamos el algoritmo por defecto (Strategy)
        AlgoritmoDeRuta algoritmo = new DijkstraStrategy();
        PlanificadorFacade facade = new PlanificadorFacade(algoritmo);
        
        // Carga del mapa: intenta desde archivo, si no existe usa demo
        System.out.println("=== PLANIFICADOR DE RUTAS OFFLINE ===");
        System.out.print("Ingrese la ruta del archivo de mapa (default: mapa.csv): ");
        String rutaArchivo = scanner.nextLine().trim();
        if (rutaArchivo.isEmpty()) rutaArchivo = "mapa.csv";
        
        try {
            Path pathMapa = Path.of(rutaArchivo);
            if (Files.exists(pathMapa)) {
                new AdaptadorMapaCSV().cargarEn(facade.obtenerGrafo(), pathMapa);
                System.out.println("✓ Mapa cargado desde: " + rutaArchivo);
            } else {
                System.out.println("⚠ Archivo '" + rutaArchivo + "' no encontrado.");
                System.out.println("  Cargando mapa de demostración en memoria...\n");
                cargarMapaDemo(facade);
            }
            System.out.println();
        } catch (Exception e) {
            System.err.println("✗ Error al cargar el mapa: " + e.getMessage());
            scanner.close();
            return;
        }

        // Menú principal
        boolean salir = false;
        while (!salir) {
            System.out.println("\n--- MENÚ ---");
            System.out.println("1. Planificar ruta");
            System.out.println("2. Planificar y exportar ruta");
            System.out.println("3. Cambiar algoritmo (actual: " + algoritmo.getClass().getSimpleName() + ")");
            System.out.println("4. Listar nodos del mapa");
            System.out.println("5. Salir");
            System.out.print("Opción: ");
            
            String opcion = scanner.nextLine();
            switch (opcion) {
                case "1" -> planificarRuta(facade, scanner);
                case "2" -> exportarRuta(facade, scanner);
                case "3" -> algoritmo = cambiarAlgoritmo(facade, scanner, algoritmo);
                case "4" -> listarNodos(facade);
                case "5" -> { 
                    salir = true; 
                    System.out.println("¡Hasta luego!"); 
                }
                default -> System.out.println("Opción inválida.");
            }
        }
        scanner.close();
    }

    private static void planificarRuta(PlanificadorFacade facade, Scanner scanner) {
        System.out.print("Nodo origen: ");
        String origen = scanner.nextLine().toUpperCase();
        System.out.print("Nodo destino: ");
        String destino = scanner.nextLine().toUpperCase();
        
        try {
            Ruta ruta = facade.planificarRuta(origen, destino);
            System.out.println("\n✓ " + ruta);
        } catch (Exception e) {
            System.err.println("✗ Error: " + e.getMessage());
        }
    }

    private static void exportarRuta(PlanificadorFacade facade, Scanner scanner) {
        System.out.print("Nodo origen: ");
        String origen = scanner.nextLine().toUpperCase();
        System.out.print("Nodo destino: ");
        String destino = scanner.nextLine().toUpperCase();
        System.out.print("Formato (csv/json): ");
        String formato = scanner.nextLine().toLowerCase();
        System.out.print("Nombre del archivo (sin extensión): ");
        String nombre = scanner.nextLine();
        
        try {
            Ruta ruta = facade.planificarRuta(origen, destino);
            facade.exportarRuta(ruta, Path.of(nombre + "." + formato), formato);
            System.out.println("✓ Ruta exportada correctamente.");
            System.out.println(ruta);
        } catch (Exception e) {
            System.err.println("✗ Error: " + e.getMessage());
        }
    }

    private static AlgoritmoDeRuta cambiarAlgoritmo(
            PlanificadorFacade facade, Scanner scanner, AlgoritmoDeRuta actual) {
        System.out.println("1. Dijkstra");
        System.out.println("2. A* (A-Star)");
        System.out.print("Seleccione: ");
        String opcion = scanner.nextLine();
        
        AlgoritmoDeRuta nuevo = switch (opcion) {
            case "1" -> new DijkstraStrategy();
            case "2" -> new AStarStrategy();
            default -> {
                System.out.println("Opción inválida, se mantiene el actual.");
                yield actual;
            }
        };
        
        facade.cambiarAlgoritmo(nuevo);
        System.out.println("✓ Algoritmo cambiado a: " + nuevo.getClass().getSimpleName());
        return nuevo;
    }

    private static void listarNodos(PlanificadorFacade facade) {
        System.out.println("\nNodos disponibles:");
        facade.obtenerGrafo().obtenerNodos()
            .forEach(n -> System.out.println("  • " + n.id() + " → (" + n.x() + ", " + n.y() + ")"));
    }

    /**
     * Carga un mapa de demostración en memoria cuando no se encuentra el archivo CSV.
     * Representa un grafo pequeño de 6 nodos con varias rutas posibles.
     */
    private static void cargarMapaDemo(PlanificadorFacade facade) {
        var g = facade.obtenerGrafo();
        
        // Nodos (ubicaciones)
        g.agregarNodo("A", 0.0, 0.0);
        g.agregarNodo("B", 3.0, 4.0);
        g.agregarNodo("C", 6.0, 0.0);
        g.agregarNodo("D", 3.0, -4.0);
        g.agregarNodo("E", 9.0, 4.0);
        g.agregarNodo("F", 9.0, -4.0);
        
        // Aristas (conexiones con distancia)
        g.agregarArista("A", "B", 5.0);
        g.agregarArista("A", "D", 5.0);
        g.agregarArista("B", "C", 5.0);
        g.agregarArista("B", "E", 7.0);
        g.agregarArista("C", "E", 5.0);
        g.agregarArista("D", "F", 7.0);
        g.agregarArista("E", "F", 5.0);
        
        System.out.println("✓ Mapa demo cargado (6 nodos, 7 aristas)");
    }
}