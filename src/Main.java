import java.util.Arrays;

// Ver README.md para el análisis de estabilidad de los algoritmos de ordenamiento.
public class Main {

    private static Persona[] crearPersonas() {
        return new Persona[]{
                new Persona("Maria", 30, "F"),
                new Persona("Carlos", 25, "M"),
                new Persona("Ana", 22, "F"),
                new Persona("Pedro", 35, "M"),
                new Persona("Zulema", 28, "F"),
                new Persona("Juan", 40, "M"),
                new Persona("Lucia", 19, "F"),
                new Persona("Andres", 33, "M")
        };
    }

    public static void main(String[] args) {
        Persona[] personas;

        System.out.println("=== BubbleSort (ordenar por nombre) ===");
        personas = crearPersonas();
        System.out.println("Original: " + Arrays.toString(personas));
        BubbleSort.bubbleSort(personas);
        System.out.println("Ordenado: " + Arrays.toString(personas));

        System.out.println();

        System.out.println("=== SelectionSort (ordenar por nombre) ===");
        personas = crearPersonas();
        System.out.println("Original: " + Arrays.toString(personas));
        SelectionSort.selectionSort(personas);
        System.out.println("Ordenado: " + Arrays.toString(personas));

        System.out.println();

        System.out.println("=== InsertionSort (ordenar por nombre) ===");
        personas = crearPersonas();
        System.out.println("Original: " + Arrays.toString(personas));
        InsertionSort.insertionSort(personas);
        System.out.println("Ordenado: " + Arrays.toString(personas));
    }
}
