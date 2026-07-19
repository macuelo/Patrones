package modelo;

import java.util.Collections;
import java.util.List;

// SRP
public record Ruta(List<Nodo> nodos, double distanciaTotal, String algoritmoUsado) {
    
    public Ruta {
        
        nodos = List.copyOf(nodos);
        if (nodos.size() < 2) {
            throw new IllegalArgumentException("Una ruta debe tener al menos origen y destino");
        }
    }
    
    public int cantidadDeParadas() {
        return nodos.size();
    }
    
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Ruta calculada con ").append(algoritmoUsado).append(":\n");
        sb.append("  Distancia total: ").append(String.format("%.2f", distanciaTotal)).append(" unidades\n");
        sb.append("  Paradas: ").append(cantidadDeParadas()).append("\n  Camino:\n");
        for (int i = 0; i < nodos.size(); i++) {
            sb.append("    ").append(i + 1).append(". ")
              .append(nodos.get(i).id())
              .append(" (").append(nodos.get(i).x()).append(", ").append(nodos.get(i).y()).append(")\n");
        }
        return sb.toString();
    }
}