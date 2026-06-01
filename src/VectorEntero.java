import java.util.Scanner;

public class VectorEntero {
    
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int[] vector = new int[10];
        int cantidad = 0;
        int numero;

        // Llenar el vector
        while (cantidad < vector.length) {
            System.out.print("Ingrese un número: ");
            numero = teclado.nextInt();

            if (numero < 0) {
                break; // Termina si el número es negativo
            }

            vector[cantidad] = numero;
            cantidad++;
        }

        // Mostrar solo los elementos ingresados
        System.out.println("\nElementos del vector:");
        for (int i = 0; i < cantidad; i++) {
            System.out.println(vector[i]);
        }

        teclado.close();
    }
}
