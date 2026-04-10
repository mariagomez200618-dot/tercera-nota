import java.util.Scanner;

public class PromedioArray {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        double[] numeros = new double[5];
        double suma = 0;

        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Ingresa el número " + (i + 1) + ": ");
            numeros[i] = scanner.nextDouble();
            suma += numeros[i];
        }

        double promedio = suma / numeros.length;

        System.out.println("\nNúmeros ingresados:");
        for (int i = 0; i < numeros.length; i++) {
            System.out.println("  Número " + (i + 1) + ": " + numeros[i]);
        }

        System.out.println("Promedio: " + promedio);

        scanner.close();
    }
}