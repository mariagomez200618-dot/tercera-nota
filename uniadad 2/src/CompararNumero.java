public class CompararNumero {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int num1, num2;

        // Solicitar números
        System.out.print("Ingrese el primer número: ");
        num1 = teclado.nextInt();

        System.out.print("Ingrese el segundo número: ");
        num2 = teclado.nextInt();

        // Condición
        if (num1 > num2) {

            int suma = num1 + num2;
            int diferencia = num1 - num2;

            System.out.println("La suma es: " + suma);
            System.out.println("La diferencia es: " + diferencia);

        } else {

            int producto = num1 * num2;
            double division = (double) num1 / num2;

            System.out.println("El producto es: " + producto);
            System.out.println("La división es: " + division);
        }

        teclado.close();
    }
}
