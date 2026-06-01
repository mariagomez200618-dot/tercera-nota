import java.util.Scanner;

public class Alumnos {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        String[] nombres = new String[100];
        int[] edades = new int[100];

        int cantidad = 0;
        String nombre;

        // Cargar datos
        while (true) {
            System.out.print("Ingrese el nombre del alumno (* para terminar): ");
            nombre = teclado.nextLine();

            if (nombre.equals("*")) {
                break;
            }

            System.out.print("Ingrese la edad: ");
            edades[cantidad] = Integer.parseInt(teclado.nextLine());

            nombres[cantidad] = nombre;
            cantidad++;
        }

        // Mostrar alumnos mayores de edad
        System.out.println("\nAlumnos mayores de edad:");
        for (int i = 0; i < cantidad; i++) {
            if (edades[i] >= 18) {
                System.out.println(nombres[i] + " - " + edades[i] + " años");
            }
        }

        // Buscar la edad máxima
        int edadMayor = 0;
        for (int i = 0; i < cantidad; i++) {
            if (edades[i] > edadMayor) {
                edadMayor = edades[i];
            }
        }

        // Mostrar los alumnos con la edad máxima
        System.out.println("\nAlumno(s) de mayor edad:");
        for (int i = 0; i < cantidad; i++) {
            if (edades[i] == edadMayor) {
                System.out.println(nombres[i] + " - " + edades[i] + " años");
            }
        }

        teclado.close();
    }
}
