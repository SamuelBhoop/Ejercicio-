# Ejercicio - Algoritmos de Ordenamiento con Clase Persona

Proyecto Java que implementa una clase `Persona` (nombre, edad, sexo) con la interfaz `Comparable`, y demuestra tres algoritmos de ordenamiento genéricos: **BubbleSort**, **SelectionSort** e **InsertionSort**.

## Estructura

| Archivo | Descripción |
|---|---|
| `Persona.java` | Clase con atributos nombre, edad y sexo. Implementa `Comparable<Persona>` comparando por nombre. |
| `BubbleSort.java` | Ordenamiento burbuja genérico. |
| `SelectionSort.java` | Ordenamiento por selección genérico. |
| `InsertionSort.java` | Ordenamiento por inserción genérico. |
| `Main.java` | Programa principal que demuestra los tres algoritmos ordenando personas por nombre. |

---

## Pregunta: Estabilidad de los Algoritmos de Ordenamiento

> **Un método de ordenamiento es estable si los elementos iguales permanecen en su orden original. ¿Cuáles de los algoritmos estudiados (BubbleSort, SelectionSort, InsertionSort) es estable y cuál no?**

### Respuesta

- **BubbleSort: ES ESTABLE.** Solo intercambia elementos adyacentes cuando el de la izquierda es estrictamente mayor que el de la derecha (`>`). Si dos elementos son iguales, nunca se intercambian, por lo que conservan su posición relativa original.

- **InsertionSort: ES ESTABLE.** Al insertar un elemento, se desplazan hacia la derecha solo los elementos estrictamente mayores (`>`). Cuando encuentra un elemento igual, se detiene y lo coloca justo después, preservando así el orden relativo de los elementos iguales.

- **SelectionSort: NO ES ESTABLE.** Al encontrar el mínimo y hacer un intercambio directo con la posición actual, puede saltar por encima de elementos iguales y alterar su orden relativo original.
  - **Ejemplo:** dado `[4a, 3, 4b, 1]`, al seleccionar el mínimo (`1`) e intercambiarlo con `4a`, se obtiene `[1, 3, 4b, 4a]`, donde `4b` aparece antes que `4a`, invirtiendo el orden original.

### Resumen

| Algoritmo | ¿Es estable? |
|---|---|
| BubbleSort | ✅ Sí |
| InsertionSort | ✅ Sí |
| SelectionSort | ❌ No |
