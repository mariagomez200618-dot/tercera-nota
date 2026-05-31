public class SueldoOperario {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        double sueldo, sueldoFinal;
        int antiguedad;

        // Ingresar datos
        System.out.print("Ingrese el sueldo del operario: ");
        sueldo = teclado.nextDouble();

        System.out.print("Ingrese los años de antigüedad: ");
        antiguedad = teclado.nextInt();

        // Condiciones
        if (sueldo < 500 && antiguedad >= 10) {

            sueldoFinal = sueldo + (sueldo * 0.20);
            System.out.println("El sueldo a pagar es: " + sueldoFinal);

        } else if (sueldo < 500 && antiguedad < 10) {

            sueldoFinal = sueldo + (sueldo * 0.05);
            System.out.println("El sueldo a pagar es: " + sueldoFinal);

        } else {

            System.out.println("El sueldo sin cambios es: " + sueldo);
        }

        teclado.close();
    }
}
