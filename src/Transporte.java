import java.util.Scanner;

public class Transporte {
     public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int conductores = 3; // Puedes cambiar la cantidad

        String[] nombres = new String[conductores];
        int[][] kms = new int[conductores][7];
        int[] total_kms = new int[conductores];

        // Cargar nombres y kilómetros
        for (int i = 0; i < conductores; i++) {

            System.out.print("Ingrese el nombre del conductor " + (i + 1) + ": ");
            nombres[i] = teclado.nextLine();

            System.out.println("Kilómetros recorridos durante la semana:");

            for (int j = 0; j < 7; j++) {
                System.out.print("Día " + (j + 1) + ": ");
                kms[i][j] = teclado.nextInt();
                total_kms[i] += kms[i][j];
            }

            teclado.nextLine(); // Limpiar buffer
        }

        // Mostrar resultados
        System.out.println("\nTOTAL DE KILÓMETROS POR CONDUCTOR");
        System.out.println("----------------------------------");

        for (int i = 0; i < conductores; i++) {
            System.out.println(
                "Conductor: " + nombres[i] +
                " - Total Km: " + total_kms[i]
            );
        }

        teclado.close();
    }
}
