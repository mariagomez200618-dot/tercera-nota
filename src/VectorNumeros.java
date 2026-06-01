import java.util.Random;

public class VectorNumeros {
     public static void main(String[] args) {
        
        int[] vector_numeros = new int[10];
        Random random = new Random();

        // Inicializar el vector con valores aleatorios entre 1 y 10
        for (int i = 0; i < vector_numeros.length; i++) {
            vector_numeros[i] = random.nextInt(10) + 1;
        }

        // Mostrar cada elemento junto con su cuadrado y su cubo
        System.out.println("Número\tCuadrado\tCubo");
        
        for (int i = 0; i < vector_numeros.length; i++) {
            int numero = vector_numeros[i];
            int cuadrado = numero * numero;
            int cubo = numero * numero * numero;

            System.out.println(numero + "\t" + cuadrado + "\t\t" + cubo);
        }
    }
}
