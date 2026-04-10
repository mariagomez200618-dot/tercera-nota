import java.util.Scanner;

public class RetirosBancarios {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingresa tu saldo inicial: $");
        double saldoInicial = scanner.nextDouble();

        System.out.print("Ingresa el monto de retiro semanal: $");
        double retiroSemanal = scanner.nextDouble();

        System.out.print("Ingresa el número de semanas del mes: ");
        int semanas = scanner.nextInt();

        double totalRetirado = retiroSemanal * semanas;
        double saldoFinal = saldoInicial - totalRetirado;

        System.out.println("\nSaldo inicial: $" + saldoInicial);
        System.out.println("Total retirado en el mes: $" + totalRetirado);
        System.out.println("Saldo al final del mes: $" + saldoFinal);

        scanner.close();
    }
}