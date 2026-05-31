public class NumeroMayor {
     public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int num1, num2;

        // Solicitar números
        System.out.print("Ingrese el primer número: ");
        num1 = teclado.nextInt();

        System.out.print("Ingrese el segundo número: ");
        num2 = teclado.nextInt();

        // Mostrar el mayor
        if (num1 > num2) {
            System.out.println("El número mayor es: " + num1);
        } else {
            System.out.println("El número mayor es: " + num2);
        }

        teclado.close();
    }
}
