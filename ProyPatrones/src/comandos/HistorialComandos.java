/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package comandos;

import modelo.Grafo;

/**
 *
 * @author bassf
 */
public class HistorialComandos {
    private final java.util.Stack<Comando> historial = new java.util.Stack<>();

    public void ejecutarComando(Comando comando, Grafo grafo) {
        comando.ejecutar(grafo);
        historial.push(comando);
    }

    public void deshacer(Grafo grafo) {
        if (!historial.isEmpty()) {
            Comando ultimo = historial.pop();
            ultimo.deshacer(grafo);
        }
    }
}