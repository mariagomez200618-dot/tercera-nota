import java.util.Scanner;

public class VectorInverso {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        String[] vector1 = new String[5];
        String[] vector2 = new String[5];

        // Leer datos
        System.out.println("Ingrese 5 cadenas de texto:");
        for (int i = 0; i < vector1.length; i++) {
            System.out.print("Cadena " + (i + 1) + ": ");
            vector1[i] = teclado.nextLine();
        }

        // Copiar en orden inverso
        for (int i = 0; i < vector1.length; i++) {
            vector2[i] = vector1[vector1.length - 1 - i];
        }

        // Mostrar el vector invertido
        System.out.println("\nVector en orden inverso:");
        for (int i = 0; i < vector2.length; i++) {
            System.out.println("Posición " + i + ": " + vector2[i]);
        }

        teclado.close();
    }
}
