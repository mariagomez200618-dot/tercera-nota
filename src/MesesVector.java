import java.util.Scanner;

public class MesesVector {
      public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        String[] meses = {
            "Enero", "Febrero", "Marzo", "Abril",
            "Mayo", "Junio", "Julio", "Agosto",
            "Septiembre", "Octubre", "Noviembre", "Diciembre"
        };

        int[] dias = {
            31, 28, 31, 30,
            31, 30, 31, 31,
            30, 31, 30, 31
        };

        System.out.print("Ingrese un número de mes (1-12): ");
        int mes = teclado.nextInt();

        if (mes >= 1 && mes <= 12) {
            System.out.println("Mes: " + meses[mes - 1]);
            System.out.println("Días: " + dias[mes - 1]);
        } else {
            System.out.println("Número de mes inválido.");
        }

        teclado.close();
    }
}
