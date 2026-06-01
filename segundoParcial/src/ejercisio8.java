import java.util.Scanner;

public class ejercisio8 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Ingrese la cantidad de clientes: ");
        int n = teclado.nextInt();

        int[] gastos = new int[n];

        int entre20000y100000 = 0;
        int mayor100000 = 0;
        int totalDinero = 0;

        // Cargar gastos
        for (int i = 0; i < n; i++) {
            System.out.print("Ingrese el gasto del cliente " + (i + 1) + ": $");
            gastos[i] = teclado.nextInt();

            totalDinero += gastos[i];

            if (gastos[i] >= 20000 && gastos[i] <= 100000) {
                entre20000y100000++;
            } else if (gastos[i] > 100000) {
                mayor100000++;
            }
        }

        // Mostrar resultados
        System.out.println("\nClientes que gastaron entre $20.000 y $100.000: " + entre20000y100000);
        System.out.println("Clientes que gastaron más de $100.000: " + mayor100000);
        System.out.println("Total de dinero recibido por el restaurante: $" + totalDinero);

        teclado.close();
    }
}
