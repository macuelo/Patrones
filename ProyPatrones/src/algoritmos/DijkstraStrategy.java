/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package algoritmos;

import java.util.List;
import modelo.Grafo;
import modelo.Nodo;

/**
 *
 * @author bassf
 */
public class DijkstraStrategy implements AlgoritmoDeRuta {
    @Override
    public List<Nodo> calcular(Grafo grafo, Nodo inicio, Nodo fin) {
        
        System.out.println("Calculando con Dijkstra...");
        return List.of(inicio, fin); // Retorno mock para brevedad
    }
}