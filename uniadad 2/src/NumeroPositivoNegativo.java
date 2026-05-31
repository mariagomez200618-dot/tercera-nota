public class NumeroPositivoNegativo {
        public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int numero;

        // Solicitar número
        System.out.print("Ingrese un número entero: ");
        numero = teclado.nextInt();

        // Verificar el número
        if (numero > 0) {

            System.out.println("El número es positivo");

        } else if (numero < 0) {

            System.out.println("El número es negativo");

        } else {

            System.out.println("El número es nulo");
        }

        teclado.close();
    }
}
