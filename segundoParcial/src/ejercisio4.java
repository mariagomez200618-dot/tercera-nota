import java.util.Scanner;

public class ejercisio4 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Ingrese la cantidad de estudiantes: ");
        int n = teclado.nextInt();

        double[] notas = new double[n];

        int aprobados3a4 = 0;
        int aprobadosMayor4 = 0;
        double sumaNotas = 0;

        // Cargar notas
        for (int i = 0; i < n; i++) {
            System.out.print("Ingrese la nota del estudiante " + (i + 1) + ": ");
            notas[i] = teclado.nextDouble();

            sumaNotas += notas[i];

            if (notas[i] >= 3.0 && notas[i] <= 4.0) {
                aprobados3a4++;
            } else if (notas[i] > 4.0) {
                aprobadosMayor4++;
            }
        }

        // Mostrar resultados
        System.out.println("\nEstudiantes con nota entre 3.0 y 4.0: " + aprobados3a4);
        System.out.println("Estudiantes con nota mayor a 4.0: " + aprobadosMayor4);
        System.out.println("Suma total de las notas: " + sumaNotas);

        teclado.close();
    }
}
