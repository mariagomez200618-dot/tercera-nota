import java.util.Scanner;

public class Matriz5x5 {
     public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int[][] matriz = new int[5][5];

        // Cargar la matriz
        System.out.println("Ingrese los valores de la matriz 5x5:");
        for (int fila = 0; fila < 5; fila++) {
            for (int columna = 0; columna < 5; columna++) {
                System.out.print("Elemento [" + fila + "][" + columna + "]: ");
                matriz[fila][columna] = teclado.nextInt();
            }
        }

        // Suma de cada fila
        System.out.println("\nSuma de cada fila:");
        for (int fila = 0; fila < 5; fila++) {
            int sumaFila = 0;

            for (int columna = 0; columna < 5; columna++) {
                sumaFila += matriz[fila][columna];
            }

            System.out.println("Fila " + (fila + 1) + ": " + sumaFila);
        }

        // Suma de cada columna
        System.out.println("\nSuma de cada columna:");
        for (int columna = 0; columna < 5; columna++) {
            int sumaColumna = 0;

            for (int fila = 0; fila < 5; fila++) {
                sumaColumna += matriz[fila][columna];
            }

            System.out.println("Columna " + (columna + 1) + ": " + sumaColumna);
        }

        teclado.close();
    }
}
