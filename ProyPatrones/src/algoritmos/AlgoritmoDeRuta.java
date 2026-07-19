package algoritmos;

import modelo.Grafo;
import modelo.Nodo;
import java.util.List;

public interface AlgoritmoDeRuta {
    List<Nodo> calcular(Grafo grafo, Nodo inicio, Nodo fin);
}

