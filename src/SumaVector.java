import java.util.Scanner;

public class SumaVector {
     public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int[] vector1 = new int[5];
        int[] vector2 = new int[5];
        int[] vector3 = new int[5];

        // Cargar vector1
        System.out.println("Ingrese los valores del vector1:");
        for (int i = 0; i < vector1.length; i++) {
            System.out.print("Posición " + i + ": ");
            vector1[i] = teclado.nextInt();
        }

        // Cargar vector2
        System.out.println("\nIngrese los valores del vector2:");
        for (int i = 0; i < vector2.length; i++) {
            System.out.print("Posición " + i + ": ");
            vector2[i] = teclado.nextInt();
        }

        // Sumar los vectores
        for (int i = 0; i < vector3.length; i++) {
            vector3[i] = vector1[i] + vector2[i];
        }

        // Mostrar vector3
        System.out.println("\nResultado (vector3 = vector1 + vector2):");
        for (int i = 0; i < vector3.length; i++) {
            System.out.println("Posición " + i + ": " + vector3[i]);
        }

        teclado.close();
    }
}
