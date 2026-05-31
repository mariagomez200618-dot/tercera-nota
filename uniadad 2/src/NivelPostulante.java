public class NivelPostulante {
     public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int totalPreguntas, respuestasCorrectas;
        double porcentaje;

        // Ingresar datos
        System.out.print("Ingrese la cantidad total de preguntas: ");
        totalPreguntas = teclado.nextInt();

        System.out.print("Ingrese la cantidad de respuestas correctas: ");
        respuestasCorrectas = teclado.nextInt();

        // Calcular porcentaje
        porcentaje = (respuestasCorrectas * 100.0) / totalPreguntas;

        // Mostrar nivel
        if (porcentaje >= 90) {

            System.out.println("Nivel máximo");

        } else if (porcentaje >= 75) {

            System.out.println("Nivel medio");

        } else if (porcentaje >= 50) {

            System.out.println("Nivel regular");

        } else {

            System.out.println("Fuera de nivel");
        }

        teclado.close();
    }
}
