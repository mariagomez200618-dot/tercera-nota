import java.util.Scanner;

public class ejercisio2 {
     public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Ingrese la cantidad de personas: ");
        int n = teclado.nextInt();

        int[] edades = new int[n];

        int entre18y30 = 0;
        int mayores30 = 0;
        int sumaEdades = 0;

        // Cargar edades
        for (int i = 0; i < n; i++) {
            System.out.print("Ingrese la edad de la persona " + (i + 1) + ": ");
            edades[i] = teclado.nextInt();

            sumaEdades += edades[i];

            if (edades[i] >= 18 && edades[i] <= 30) {
                entre18y30++;
            } else if (edades[i] > 30) {
                mayores30++;
            }
        }

        // Mostrar resultados
        System.out.println("\nCantidad de personas entre 18 y 30 años: " + entre18y30);
        System.out.println("Cantidad de personas mayores de 30 años: " + mayores30);
        System.out.println("Suma total de las edades: " + sumaEdades);

        teclado.close();
    }
}
