package persistencia;

import modelo.Grafo;
import java.nio.file.Files;
import java.nio.file.Path;

public class AdaptadorMapaCSV implements CargadorDeMapas {
    
    @Override
    public void cargarEn(Grafo grafo, Path archivo) {
        try {
            Files.lines(archivo)
                .map(String::trim)
                .filter(linea -> !linea.isEmpty() && !linea.startsWith("#"))
                .forEach(linea -> {
                    String[] partes = linea.split(",");
                    String tipo = partes[0].trim().toUpperCase();
                    
                    if ("N".equals(tipo) && partes.length >= 4) {
                        // Formato: N,id,x,y
                        String id = partes[1].trim();
                        double x = Double.parseDouble(partes[2].trim());
                        double y = Double.parseDouble(partes[3].trim());
                        grafo.agregarNodo(id, x, y);
                    } 
                    else if ("A".equals(tipo) && partes.length >= 4) {
                        // Formato: A,origen,destino,peso
                        String origen = partes[1].trim();
                        String destino = partes[2].trim();
                        double peso = Double.parseDouble(partes[3].trim());
                        grafo.agregarArista(origen, destino, peso);
                    }
                });
        } catch (Exception e) {
            throw new RuntimeException("Error al adaptar el archivo CSV: " + e.getMessage(), e);
        }
    }
}