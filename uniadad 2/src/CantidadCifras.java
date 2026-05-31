public class CantidadCifras {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int numero;

        // Solicitar número
        System.out.print("Ingrese un número positivo: ");
        numero = teclado.nextInt();

        // Verificar cantidad de cifras
        if (numero >= 0 && numero < 10) {

            System.out.println("El número tiene 1 cifra");

        } else if (numero >= 10 && numero < 100) {

            System.out.println("El número tiene 2 cifras");

        } else if (numero >= 100 && numero < 1000) {

            System.out.println("El número tiene 3 cifras");

        } else {

            System.out.println("Error: el número tiene más de 3 cifras");
        }

        teclado.close();
    }
}