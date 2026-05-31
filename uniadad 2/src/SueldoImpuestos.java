public class SueldoImpuestos {
     public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        double sueldo;

        // Ingresar sueldo
        System.out.print("Ingrese el sueldo de la persona: ");
        sueldo = teclado.nextDouble();

        // Verificar condición
        if (sueldo > 3000) {
            System.out.println("Debe abonar impuestos");
        }

        teclado.close();
    }
}
