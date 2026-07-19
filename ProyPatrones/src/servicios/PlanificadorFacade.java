package servicios;

import algoritmos.AlgoritmoDeRuta;
import comandos.HistorialComandos;
import modelo.Grafo;
import modelo.Nodo;
import modelo.Ruta;
import persistencia.Exportador;
import persistencia.ExportadorFactory;

import java.nio.file.Path;
import java.util.List;

public class PlanificadorFacade {
    private final Grafo grafo = new Grafo();
    private final HistorialComandos historial = new HistorialComandos();
    private AlgoritmoDeRuta algoritmoActual;

    public PlanificadorFacade(AlgoritmoDeRuta algoritmoActual) {
        this.algoritmoActual = algoritmoActual;
    }

    public void cambiarAlgoritmo(AlgoritmoDeRuta nuevoAlgoritmo) {
        this.algoritmoActual = nuevoAlgoritmo;
    }

    public Grafo obtenerGrafo() { return grafo; }

    public void agregarNodo(String id, double x, double y) {
        grafo.agregarNodo(id, x, y);
    }
    //  Ahora devuelve un objeto Ruta enriquecido
    public Ruta planificarRuta(String idInicio, String idFin) {
        Nodo inicio = grafo.obtenerNodo(idInicio);
        Nodo fin = grafo.obtenerNodo(idFin);
        if (inicio == null || fin == null) {
            throw new IllegalArgumentException("Nodo origen o destino no existe");
        }
        
        List<Nodo> nodosRuta = algoritmoActual.calcular(grafo, inicio, fin);
        double distancia = calcularDistanciaTotal(nodosRuta);
        String nombreAlgoritmo = algoritmoActual.getClass().getSimpleName();
        
        return new Ruta(nodosRuta, distancia, nombreAlgoritmo);
    }
    private double calcularDistanciaTotal(List<Nodo> nodos) {
        double total = 0;
        for (int i = 0; i < nodos.size() - 1; i++) {
            Nodo a = nodos.get(i);
            Nodo b = nodos.get(i + 1);
            total += Math.sqrt(Math.pow(b.x() - a.x(), 2) + Math.pow(b.y() - a.y(), 2));
        }
        return total;
    }
    //  Nueva funcionalidad: exportar usando Factory Method
    public void exportarRuta(Ruta ruta, Path destino, String formato) {
        Exportador exportador = ExportadorFactory.crear(formato); // Factory Method
        exportador.exportar(ruta, destino);
    }
}