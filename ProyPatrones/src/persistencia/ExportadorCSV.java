package persistencia;

import modelo.Ruta;
import java.io.PrintWriter;
import java.nio.file.Path;

public class ExportadorCSV implements Exportador {
    @Override
    public void exportar(Ruta ruta, Path destino) {
        try (PrintWriter writer = new PrintWriter(destino.toFile())) {
            writer.println("orden,id,x,y");
            for (int i = 0; i < ruta.nodos().size(); i++) {
                var n = ruta.nodos().get(i);
                writer.printf("%d,%s,%.2f,%.2f%n", i + 1, n.id(), n.x(), n.y());
            }
        } catch (Exception e) {
            throw new RuntimeException("Error exportando a CSV", e);
        }
    }
    
    @Override
    public String getExtension() { return ".csv"; }
}