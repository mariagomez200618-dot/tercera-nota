import java.util.Scanner;

public class Quiniela {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        // 15 partidos y 2 equipos por partido
        String[][] equipos = new String[15][2];

        // Goles de cada equipo
        int[][] resultados = new int[15][2];

        // Cargar datos
        for (int i = 0; i < 15; i++) {

            System.out.println("\nPartido " + (i + 1));

            System.out.print("Nombre del equipo local: ");
            equipos[i][0] = teclado.nextLine();

            System.out.print("Nombre del equipo visitante: ");
            equipos[i][1] = teclado.nextLine();

            System.out.print("Goles de " + equipos[i][0] + ": ");
            resultados[i][0] = teclado.nextInt();

            System.out.print("Goles de " + equipos[i][1] + ": ");
            resultados[i][1] = teclado.nextInt();

            teclado.nextLine(); // Limpiar buffer
        }

        // Mostrar resultados de la quiniela
        System.out.println("\n===== RESULTADOS DE LA QUINIELA =====");

        for (int i = 0; i < 15; i++) {

            System.out.print(
                equipos[i][0] + " " + resultados[i][0] +
                " - " + resultados[i][1] + " " +
                equipos[i][1] + " -> "
            );

            if (resultados[i][0] > resultados[i][1]) {
                System.out.println("1");
            } else if (resultados[i][0] < resultados[i][1]) {
                System.out.println("2");
            } else {
                System.out.println("X");
            }
        }

        teclado.close();
    }
}
