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
public record AgregarNodoCommand(String id, double x, double y) implements Comando {
    @Override
    public void ejecutar(Grafo grafo) { grafo.agregarNodo(id, x, y); }
    
    @Override
    public void deshacer(Grafo grafo) { 
        
        System.out.println("Deshaciendo: Nodo " + id + " eliminado."); 
    }
}