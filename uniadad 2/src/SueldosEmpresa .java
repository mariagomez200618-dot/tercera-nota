public class SueldosEmpresa  {
     public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int n;
        double sueldo;
        int entre100y300 = 0;
        int mayores300 = 0;
        double gastoEmpresa = 0;

        // Cantidad de empleados
        System.out.print("Ingrese la cantidad de empleados: ");
        n = teclado.nextInt();

        // Ingresar sueldos
        for (int i = 1; i <= n; i++) {

            System.out.print("Ingrese el sueldo del empleado " + i + ": ");
            sueldo = teclado.nextDouble();

            // Contadores
            if (sueldo >= 100 && sueldo <= 300) {

                entre100y300++;

            } else if (sueldo > 300) {

                mayores300++;
            }

            // Acumular gasto total
            gastoEmpresa += sueldo;
        }

        // Mostrar resultados
        System.out.println("Empleados que cobran entre $100 y $300: " + entre100y300);
        System.out.println("Empleados que cobran más de $300: " + mayores300);
        System.out.println("Gasto total en sueldos: $" + gastoEmpresa);

        teclado.close();
    }
}
