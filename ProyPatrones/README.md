
 ️ Planificador de Rutas Offline

Sistema de escritorio (CLI) en Java 17 para el cálculo y exportación de rutas óptimas entre ubicaciones, diseñado aplicando rigurosamente los principios **SOLID**, patrones de diseño **GoF** y principios **GRASP**.

  Objetivo
Permitir a un usuario cargar un mapa desde un archivo CSV, calcular la ruta óptima entre dos puntos usando diferentes algoritmos (Dijkstra, A*), y exportar el resultado a distintos formatos (CSV, JSON).

 ️ Stack 
- **Lenguaje:** Java 17+
- **Gestión de dependencias:** Apache Maven
- **CLI:** Scanner nativo de Java
- **Persistencia:** Archivos CSV (formato propio)

 Cómo Ejecutar 

 Opción A: Desde NetBeans / IntelliJ / Eclipse
1. Abre el proyecto en tu IDE (debe reconocer el `pom.xml` como proyecto Maven).
2. Espera a que se descarguen las dependencias.
3. Ejecuta la clase principal: `com.rutas.App`
4. Sigue las instrucciones en la consola.

 Opción B: Desde la terminal (con Maven instalado)
```bash
# 1. Compilar el proyecto
mvn clean compile

# 2. Ejecutar la aplicación
mvn exec:java -Dexec.mainClass="com.rutas.App"
```

 Estructura del Proyecto

```text
PlanificadorRutas/
├── pom.xml                         # Configuración Maven y dependencias
├── README.md                       # Este archivo
├── mapa.csv                        # Archivo de datos (opcional, hay demo por defecto)
│
└── src/
    ├── main/java/com/rutas/
    │   ├── App.java                # Punto de entrada (CLI con menú)
    │   │
    │   ├── modelo/                 # Entidades de dominio
    │   │   ├── Nodo.java           #   record inmutable
    │   │   ├── Arista.java         #   record inmutable
    │   │   ├── Grafo.java          #   Information Expert + Creator (GRASP)
    │   │   └── Ruta.java           #   Entidad resultado
    │   │
    │   ├── algoritmos/             # Patrón Strategy (Comportamiento)
    │   │   ├── AlgoritmoDeRuta.java
    │   │   ├── DijkstraStrategy.java
    │   │   └── AStarStrategy.java
    │   │
    │   ├── comandos/               # Patrón Command (Comportamiento)
    │   │   ├── Comando.java        #   sealed interface
    │   │   ├── AgregarNodoCommand.java
    │   │   └── HistorialComandos.java
    │   │
    │   ├── persistencia/           # Adapter + Factory Method
    │   │   ├── CargadorDeMapas.java
    │   │   ├── AdaptadorMapaCSV.java    # Adapter
    │   │   ├── Exportador.java
    │   │   ├── ExportadorCSV.java
    │   │   ├── ExportadorJSON.java
    │   │   └── ExportadorFactory.java   # Factory Method
    │   │
    │   └── servicios/              # Patrón Facade
    │       └── PlanificadorFacade.java
    │
    └── test/java/com/rutas/
        └── servicios/
            └── PlanificadorFacadeTest.java
```

 Patrones de Diseño Aplicados

 Patrones GoF (6 aplicados)
| Patrón | Categoría | Clases |

| **Strategy** | Comportamiento | `AlgoritmoDeRuta`, `DijkstraStrategy`, `AStarStrategy` |
| **Command** | Comportamiento | `Comando`, `AgregarNodoCommand`, `HistorialComandos` |
| **Adapter** | Estructural | `CargadorDeMapas`, `AdaptadorMapaCSV` |
| **Facade** | Estructural | `PlanificadorFacade` |
| **Factory Method** | Creacional | `ExportadorFactory`, `ExportadorCSV`, `ExportadorJSON` |

 Principios SOLID
- **SRP:** Cada clase tiene una única responsabilidad.
- **OCP:** Nuevos algoritmos o formatos se agregan sin modificar código existente.
- **LSP:** Las estrategias son intercambiables sin romper el sistema.
- **ISP:** Interfaces pequeñas y específicas (`CargadorDeMapas`, `Exportador`).
- **DIP:** El `Facade` depende de abstracciones, no de implementaciones concretas.

 Principios GRASP
- **Information Expert:** `Grafo` conoce sus nodos y aristas.
- **Creator:** `Grafo` crea sus propios `Nodo` y `Arista`.
- **Controller:** `PlanificadorFacade` coordina las operaciones del sistema.
- **Low Coupling:** Las capas se comunican mediante interfaces.

 Flujo de Uso

1. El usuario ejecuta `App.java`.
2. El sistema carga un mapa (desde CSV o el demo por defecto).
3. El usuario elige un algoritmo (Dijkstra o A*).
4. El usuario ingresa origen y destino.
5. El `PlanificadorFacade` delega al algoritmo seleccionado.
6. Se muestra la ruta calculada con distancia total.
7. Opcionalmente, el usuario puede exportar la ruta a CSV o JSON.

 Documentación Adicional
- Ver archivo `Documentacion_Tecnica.pdf` para el detalle completo de evidencias SOLID, GoF y GRASP.
- Ver video demo en el enlace: `[PEGA AQUÍ EL LINK DE TU VIDEO]`

 
Ismael Quispe Gamarra 
Curso: Diseño de Patrones  
Fecha: Julio 2026