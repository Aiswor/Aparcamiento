# Aparcamiento

Ejercicio T3.1 de Entornos de Desarrollo.

Programa en Java que controla un aparcamiento de 3 plantas con 5 plazas cada una. Las plazas se guardan en una matriz de 3x5, donde 0 es libre y 1 es ocupada.

El programa pide el estado de cada plaza, si metes algo que no sea 0 o 1 te lo vuelve a pedir y luego muestra:

- cada planta con sus plazas y cuántas libres tiene
- el total de plazas libres y ocupadas
- la planta con más plazas libres, si empatan salen todas

## Cómo ejecutarlo

Hace falta tener Java instalado.

```
javac -d out Aparcamiento.java
java -cp out Aparcamiento
```

## Ejemplo

```
=== Estado del aparcamiento ===
Planta 1: [ ][X][ ][X][X]  -> 2 plazas libres
Planta 2: [X][X][X][X][X]  -> 0 plazas libres
Planta 3: [ ][ ][X][X][X]  -> 2 plazas libres

Total libres: 4
Total ocupadas: 11

Planta(s) con más plazas libres: 1, 3 (2 libres)
```
