import java.util.Scanner;

public class Temperaturas {
     public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        double[] tempMin = new double[5];
        double[] tempMax = new double[5];

        // Ingreso de temperaturas
        for (int i = 0; i < 5; i++) {
            System.out.println("Día " + (i + 1));

            System.out.print("Temperatura mínima: ");
            tempMin[i] = teclado.nextDouble();

            System.out.print("Temperatura máxima: ");
            tempMax[i] = teclado.nextDouble();
        }

        // Temperatura media de cada día
        System.out.println("\nTemperatura media de cada día:");
        for (int i = 0; i < 5; i++) {
            double media = (tempMin[i] + tempMax[i]) / 2;
            System.out.println("Día " + (i + 1) + ": " + media + " °C");
        }

        // Buscar la menor temperatura
        double menor = tempMin[0];
        for (int i = 1; i < 5; i++) {
            if (tempMin[i] < menor) {
                menor = tempMin[i];
            }
        }

        // Mostrar los días con menor temperatura
        System.out.println("\nDías con la menor temperatura mínima (" + menor + " °C):");
        for (int i = 0; i < 5; i++) {
            if (tempMin[i] == menor) {
                System.out.println("Día " + (i + 1));
            }
        }

        // Buscar temperatura máxima ingresada por el usuario
        System.out.print("\nIngrese una temperatura máxima a buscar: ");
        double temperaturaBuscar = teclado.nextDouble();

        boolean encontrada = false;

        System.out.println("Días cuya temperatura máxima coincide:");
        for (int i = 0; i < 5; i++) {
            if (tempMax[i] == temperaturaBuscar) {
                System.out.println("Día " + (i + 1));
                encontrada = true;
            }
        }

        if (!encontrada) {
            System.out.println("No existe ningún día con esa temperatura máxima.");
        }

        teclado.close();
    }
}