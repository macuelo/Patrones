package persistencia;

import modelo.Ruta;
import java.nio.file.Path;

// DIP
public interface Exportador {
    void exportar(Ruta ruta, Path destino);
    String getExtension();
}