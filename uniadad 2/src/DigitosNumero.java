public class DigitosNumero {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int numero;

        // Solicitar número
        System.out.print("Ingrese un número entre 1 y 99: ");
        numero = teclado.nextInt();

        // Verificar cantidad de dígitos
        if (numero >= 10) {
            System.out.println("El número tiene dos dígitos");
        } else {
            System.out.println("El número tiene un dígito");
        }

        teclado.close();
    }
}
