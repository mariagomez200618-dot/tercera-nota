import java.util.Random;

public class OrdenarVector {
     public static void main(String[] args) {

        int[] vector = new int[10];
        Random aleatorio = new Random();

        // Inicializar el vector con valores aleatorios
        System.out.println("Vector original:");
        for (int i = 0; i < vector.length; i++) {
            vector[i] = aleatorio.nextInt(100) + 1; // Números entre 1 y 100
            System.out.print(vector[i] + " ");
        }

        // Ordenar de menor a mayor (método burbuja)
        for (int i = 0; i < vector.length - 1; i++) {
            for (int j = 0; j < vector.length - 1 - i; j++) {
                if (vector[j] > vector[j + 1]) {
                    int aux = vector[j];
                    vector[j] = vector[j + 1];
                    vector[j + 1] = aux;
                }
            }
        }

        // Mostrar el vector ordenado
        System.out.println("\n\nVector ordenado de menor a mayor:");
        for (int i = 0; i < vector.length; i++) {
            System.out.print(vector[i] + " ");
        }
    }
}
