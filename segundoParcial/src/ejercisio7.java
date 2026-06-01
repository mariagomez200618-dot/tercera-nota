import java.util.Scanner;

public class ejercisio7 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Ingrese la cantidad de operarios: ");
        int n = teclado.nextInt();

        int[] produccion = new int[n];

        int entre10y100 = 0;
        int mayor100 = 0;
        int produccionTotal = 0;

        // Cargar producción
        for (int i = 0; i < n; i++) {
            System.out.print("Ingrese la producción del operario " + (i + 1) + ": ");
            produccion[i] = teclado.nextInt();

            produccionTotal += produccion[i];

            if (produccion[i] >= 10 && produccion[i] <= 100) {
                entre10y100++;
            } else if (produccion[i] > 100) {
                mayor100++;
            }
        }

        // Mostrar resultados
        System.out.println("\nOperarios que produjeron entre 10 y 100 unidades: " + entre10y100);
        System.out.println("Operarios que produjeron más de 100 unidades: " + mayor100);
        System.out.println("Producción total de la fábrica: " + produccionTotal + " unidades");

        teclado.close();
    }
}
