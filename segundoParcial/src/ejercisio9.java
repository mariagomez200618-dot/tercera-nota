import java.util.Scanner;

public class ejercisio9 {
     public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Ingrese la cantidad de vehículos: ");
        int n = teclado.nextInt();

        int[] kilometros = new int[n];

        int entre10y300 = 0;
        int mayor300 = 0;
        int totalKilometros = 0;

        // Cargar kilómetros recorridos
        for (int i = 0; i < n; i++) {
            System.out.print("Ingrese los kilómetros recorridos por el vehículo " + (i + 1) + ": ");
            kilometros[i] = teclado.nextInt();

            totalKilometros += kilometros[i];

            if (kilometros[i] >= 10 && kilometros[i] <= 300) {
                entre10y300++;
            } else if (kilometros[i] > 300) {
                mayor300++;
            }
        }

        // Mostrar resultados
        System.out.println("\nVehículos que recorrieron entre 10 km y 300 km: " + entre10y300);
        System.out.println("Vehículos que recorrieron más de 300 km: " + mayor300);
        System.out.println("Total de kilómetros recorridos por la flota: " + totalKilometros + " km");

        teclado.close();
    }
}
