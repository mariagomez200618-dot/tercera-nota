import java.util.Scanner;

public class ComparacionNumeros {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingresa el primer número: ");
        double num1 = scanner.nextDouble();

        System.out.print("Ingresa el segundo número: ");
        double num2 = scanner.nextDouble();

        System.out.print("Ingresa el tercer número: ");
        double num3 = scanner.nextDouble();

        boolean resultado = (num1 > num2) && (num1 < num3);

        System.out.println("¿El primer número es mayor que el segundo Y menor que el tercero?");
        System.out.println("Resultado: " + resultado);

        scanner.close();
    }
}