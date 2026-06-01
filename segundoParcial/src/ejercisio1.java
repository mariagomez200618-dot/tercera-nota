import java.util.Scanner;

public class ejercisio1 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Ingrese la cantidad de empleados: ");
        int n = teclado.nextInt();

        int[] sueldos = new int[n];

        int entre100y300 = 0;
        int masDe300 = 0;
        int totalSueldos = 0;

        // Cargar sueldos
        for (int i = 0; i < n; i++) {
            System.out.print("Ingrese el sueldo del empleado " + (i + 1) + ": ");
            sueldos[i] = teclado.nextInt();

            totalSueldos += sueldos[i];

            if (sueldos[i] >= 100 && sueldos[i] <= 300) {
                entre100y300++;
            } else if (sueldos[i] > 300) {
                masDe300++;
            }
        }

        // Resultados
        System.out.println("\nCantidad de empleados que cobran entre $100 y $300: " + entre100y300);
        System.out.println("Cantidad de empleados que cobran más de $300: " + masDe300);
        System.out.println("Importe total que gasta la empresa en sueldos: $" + totalSueldos);

        teclado.close();
    }
}
