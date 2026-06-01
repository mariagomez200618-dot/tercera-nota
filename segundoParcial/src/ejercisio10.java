import java.util.Scanner;

public class ejercisio10 {
     public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Ingrese la cantidad de vehículos: ");
        int n = teclado.nextInt();

        int[] pagos = new int[n];

        int entre2000y20000 = 0;
        int mayor20000 = 0;
        int totalRecaudado = 0;

        // Cargar pagos
        for (int i = 0; i < n; i++) {
            System.out.print("Ingrese el pago del vehículo " + (i + 1) + ": $");
            pagos[i] = teclado.nextInt();

            totalRecaudado += pagos[i];

            if (pagos[i] >= 2000 && pagos[i] <= 20000) {
                entre2000y20000++;
            } else if (pagos[i] > 20000) {
                mayor20000++;
            }
        }

        // Mostrar resultados
        System.out.println("\nVehículos que pagaron entre $2.000 y $20.000: " + entre2000y20000);
        System.out.println("Vehículos que pagaron más de $20.000: " + mayor20000);
        System.out.println("Total recaudado por el parqueadero: $" + totalRecaudado);

        teclado.close();
    }
}