# Plan de Pruebas Manual

## Prueba 1: Carga de mapa por defecto
**Objetivo:** Verificar que el sistema carga el mapa demo cuando no existe `mapa.csv`
**Pasos:**
1. Ejecutar `App.java` sin tener `mapa.csv` en la raíz
2. Presionar Enter cuando pida la ruta del archivo
**Resultado esperado:** Mensaje "Cargando mapa de demostración en memoria..."
**Estado:** ✅ 

## Prueba 2: Listar nodos del mapa
**Objetivo:** Verificar que el mapa se cargó correctamente
**Pasos:**
1. Ejecutar `App.java`
2. Seleccionar opción 4 (Listar nodos)
**Resultado esperado:** Mostrar 6 nodos (A, B, C, D, E, F) con sus coordenadas
**Estado:** ✅ 

## Prueba 3: Planificar ruta con Dijkstra
**Objetivo:** Verificar que el algoritmo Dijkstra calcula una ruta
**Pasos:**
1. Ejecutar `App.java`
2. Seleccionar opción 1 (Planificar ruta)
3. Ingresar origen: A
4. Ingresar destino: F
**Resultado esperado:** Mostrar ruta A → D → F con distancia ~12.00 unidades
**Estado:** ✅ 

## Prueba 4: Cambiar algoritmo (Strategy Pattern)
**Objetivo:** Verificar que se puede cambiar el algoritmo en tiempo de ejecución
**Pasos:**
1. Ejecutar `App.java`
2. Seleccionar opción 3 (Cambiar algoritmo)
3. Seleccionar 2 (A*)
4. Planificar ruta A → E
**Resultado esperado:** Mostrar que el algoritmo cambió a AStarStrategy y calcular la ruta
**Estado:** ✅ 

## Prueba 5: Exportar ruta a JSON (Factory Method)
**Objetivo:** Verificar que el sistema exporta correctamente a JSON
**Pasos:**
1. Ejecutar `App.java`
2. Seleccionar opción 2 (Exportar ruta)
3. Ingresar origen: A, destino: F
4. Ingresar formato: json
5. Ingresar nombre: ruta_test
**Resultado esperado:** Crear archivo `ruta_test.json` con la ruta en formato JSON válido
**Estado:** ✅ 

## Prueba 6: Manejo de errores - Nodo inexistente
**Objetivo:** Verificar que el sistema maneja errores gracefully
**Pasos:**
1. Ejecutar `App.java`
2. Seleccionar opción 1 (Planificar ruta)
3. Ingresar origen: A
4. Ingresar destino: Z (no existe)
**Resultado esperado:** Mostrar mensaje de error "Nodo origen o destino no existe" sin que el programa se cierre
**Estado:** ✅ 

## Prueba 7: Exportar a CSV
**Objetivo:** Verificar que el Factory Method crea el exportador correcto
**Pasos:**
1. Ejecutar `App.java`
2. Seleccionar opción 2 (Exportar ruta)
3. Ingresar formato: csv
4. Ingresar nombre: ruta_csv
**Resultado esperado:** Crear archivo `ruta_csv.csv` con formato CSV válido
**Estado:** ✅ 
