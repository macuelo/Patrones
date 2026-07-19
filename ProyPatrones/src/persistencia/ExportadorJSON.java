package persistencia;

import modelo.Ruta;
import java.io.PrintWriter;
import java.nio.file.Path;

//Exporta a JSON (sin librerías externas)
public class ExportadorJSON implements Exportador {
    @Override
    public void exportar(Ruta ruta, Path destino) {
        try (PrintWriter writer = new PrintWriter(destino.toFile())) {
            writer.println("{");
            writer.printf("  \"algoritmo\": \"%s\",%n", ruta.algoritmoUsado());
            writer.printf("  \"distanciaTotal\": %.2f,%n", ruta.distanciaTotal());
            writer.println("  \"nodos\": [");
            for (int i = 0; i < ruta.nodos().size(); i++) {
                var n = ruta.nodos().get(i);
                String coma = (i < ruta.nodos().size() - 1) ? "," : "";
                writer.printf("    {\"id\": \"%s\", \"x\": %.2f, \"y\": %.2f}%s%n",
                              n.id(), n.x(), n.y(), coma);
            }
            writer.println("  ]");
            writer.println("}");
        } catch (Exception e) {
            throw new RuntimeException("Error exportando a JSON", e);
        }
    }
    
    @Override
    public String getExtension() { return ".json"; }
}