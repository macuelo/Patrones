package comandos;

import modelo.Grafo;

public sealed interface Comando permits AgregarNodoCommand {
    void ejecutar(Grafo grafo);
    void deshacer(Grafo grafo);
}


