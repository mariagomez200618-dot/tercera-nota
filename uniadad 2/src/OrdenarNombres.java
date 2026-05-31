public class OrdenarNombres {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        String nombre1, nombre2;

        // Ingresar nombres
        System.out.print("Ingrese el primer nombre: ");
        nombre1 = teclado.nextLine();

        System.out.print("Ingrese el segundo nombre: ");
        nombre2 = teclado.nextLine();

        // Ordenar alfabéticamente
        if (nombre1.compareToIgnoreCase(nombre2) < 0) {

            System.out.println("Orden alfabético:");
            System.out.println(nombre1);
            System.out.println(nombre2);

        } else {

            System.out.println("Orden alfabético:");
            System.out.println(nombre2);
            System.out.println(nombre1);
        }

        teclado.close();
    }
}
