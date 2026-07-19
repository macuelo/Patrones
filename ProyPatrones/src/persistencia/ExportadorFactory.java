/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package persistencia;

/**
 *
 * @author bassf
 */
// qué exportador crear según el formato
public class ExportadorFactory {
    
    public static Exportador crear(String formato) {
        return switch (formato.toLowerCase()) {
            case "csv" -> new ExportadorCSV();
            case "json" -> new ExportadorJSON();
            default -> throw new IllegalArgumentException("Formato no soportado: " + formato);
        };
    }
}
