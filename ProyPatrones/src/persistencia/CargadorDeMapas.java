/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package persistencia;

/**
 *
 * @author bassf
 */

import modelo.Grafo;
import java.nio.file.Files;
import java.nio.file.Path;

public interface CargadorDeMapas { // DIP
    void cargarEn(Grafo grafo, Path archivo);
}

