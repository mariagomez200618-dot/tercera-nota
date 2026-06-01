import java.util.Scanner;

public class ejercisio6 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Ingrese la cantidad de paquetes: ");
        int n = teclado.nextInt();

        double[] pesos = new double[n];

        int entre1y20 = 0;
        int mayor20 = 0;
        double pesoTotal = 0;

        // Cargar pesos
        for (int i = 0; i < n; i++) {
            System.out.print("Ingrese el peso del paquete " + (i + 1) + " (kg): ");
            pesos[i] = teclado.nextDouble();

            pesoTotal += pesos[i];

            if (pesos[i] >= 1 && pesos[i] <= 20) {
                entre1y20++;
            } else if (pesos[i] > 20) {
                mayor20++;
            }
        }

        // Mostrar resultados
        System.out.println("\nPaquetes con peso entre 1 kg y 20 kg: " + entre1y20);
        System.out.println("Paquetes con peso mayor a 20 kg: " + mayor20);
        System.out.println("Peso total transportado: " + pesoTotal + " kg");

        teclado.close();
    }
}
