import java.util.Scanner;

public class MenuInteractivo {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("=== MENÚ DE OPERACIONES ===");
        System.out.println("1. Sumar");
        System.out.println("2. Restar");
        System.out.println("3. Multiplicar");
        System.out.println("4. Dividir");
        System.out.print("Selecciona una opción: ");
        int opcion = scanner.nextInt();

        System.out.print("Ingresa el primer número: ");
        double a = scanner.nextDouble();

        System.out.print("Ingresa el segundo número: ");
        double b = scanner.nextDouble();

        double resultado;

        switch (opcion) {
            case 1:
                resultado = a + b;
                System.out.println("Resultado: " + a + " + " + b + " = " + resultado);
                break;
            case 2:
                resultado = a - b;
                System.out.println("Resultado: " + a + " - " + b + " = " + resultado);
                break;
            case 3:
                resultado = a * b;
                System.out.println("Resultado: " + a + " * " + b + " = " + resultado);
                break;
            case 4:
                if (b != 0) {
                    resultado = a / b;
                    System.out.println("Resultado: " + a + " / " + b + " = " + resultado);
                } else {
                    System.out.println("Error: no se puede dividir entre cero.");
                }
                break;
            default:
                System.out.println("Opción no válida.");
        }

        scanner.close();
    }
}