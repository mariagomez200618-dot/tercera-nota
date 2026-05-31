public class NotasAlumnos {
      public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int nota;
        int mayoresIguales7 = 0;
        int menores7 = 0;

        // Ingresar 10 notas
        for (int i = 1; i <= 10; i++) {

            System.out.print("Ingrese la nota del alumno " + i + ": ");
            nota = teclado.nextInt();

            // Verificar nota
            if (nota >= 7) {

                mayoresIguales7++;

            } else {

                menores7++;
            }
        }

        // Mostrar resultados
        System.out.println("Cantidad de alumnos con nota mayor o igual a 7: " + mayoresIguales7);
        System.out.println("Cantidad de alumnos con nota menor a 7: " + menores7);

        teclado.close();
    }
}
