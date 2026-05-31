public class PromedioAlumno {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        double nota1, nota2, nota3, promedio;

        // Ingresar notas
        System.out.print("Ingrese la primera nota: ");
        nota1 = teclado.nextDouble();

        System.out.print("Ingrese la segunda nota: ");
        nota2 = teclado.nextDouble();

        System.out.print("Ingrese la tercera nota: ");
        nota3 = teclado.nextDouble();

        // Calcular promedio
        promedio = (nota1 + nota2 + nota3) / 3;

        // Mostrar resultado
        if (promedio >= 7) {

            System.out.println("Promocionado");

        } else if (promedio >= 4) {

            System.out.println("Regular");

        } else {

            System.out.println("Reprobado");
        }

        teclado.close();
    }
}
