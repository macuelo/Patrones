package modelo;

import java.util.*;

public class Grafo {
    private final Map<String, Nodo> nodos = new HashMap<>();
    private final List<Arista> aristas = new ArrayList<>();

    // GRASP Creator: El Grafo crea y gestiona sus propios nodos
    public void agregarNodo(String id, double x, double y) {
        nodos.put(id, new Nodo(id, x, y));
    }

    public void agregarArista(String idOrigen, String idDestino, double peso) {
        Nodo origen = nodos.get(idOrigen);
        Nodo destino = nodos.get(idDestino);
        if (origen != null && destino != null) {
            aristas.add(new Arista(origen, destino, peso));
        }
    }

    // GRASP Information Expert: El grafo tiene los datos, él provee los accesos
    public Collection<Nodo> obtenerNodos() { return nodos.values(); }
    public Collection<Arista> obtenerAristas() { return aristas; }
    public Nodo obtenerNodo(String id) { return nodos.get(id); }

    public void eliminarNodo(String id) {
        nodos.remove(id);
        // También eliminamos las aristas que conectaban con ese nodo
        aristas.removeIf(a -> 
            a.origen().id().equals(id) || a.destino().id().equals(id)
        );
    }
    
    
}