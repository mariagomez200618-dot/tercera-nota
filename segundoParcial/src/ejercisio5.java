import java.util.Scanner;

public class ejercisio5 {
      public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Ingrese la cantidad de apartamentos: ");
        int n = teclado.nextInt();

        int[] consumos = new int[n];

        int entre1y50 = 0;
        int mayor50 = 0;
        int consumoTotal = 0;

        // Cargar consumos
        for (int i = 0; i < n; i++) {
            System.out.print("Ingrese el consumo del apartamento " + (i + 1) + " (m³): ");
            consumos[i] = teclado.nextInt();

            consumoTotal += consumos[i];

            if (consumos[i] >= 1 && consumos[i] <= 50) {
                entre1y50++;
            } else if (consumos[i] > 50) {
                mayor50++;
            }
        }

        // Mostrar resultados
        System.out.println("\nApartamentos con consumo entre 1 y 50 m³: " + entre1y50);
        System.out.println("Apartamentos con consumo mayor a 50 m³: " + mayor50);
        System.out.println("Consumo total de agua de la unidad residencial: " + consumoTotal + " m³");

        teclado.close();
    }
}
