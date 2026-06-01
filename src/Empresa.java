import java.util.Scanner;

public class Empresa {
     public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        double[] precios = new double[5];
        int[][] cantidades = new int[5][4]; 
        
       
        System.out.println("Ingrese los precios de los 5 artículos:");
        for (int i = 0; i < 5; i++) {
            System.out.print("Precio del artículo " + (i + 1) + ": ");
            precios[i] = teclado.nextDouble();
        }

        // Leer cantidades vendidas
        System.out.println("\nIngrese las cantidades vendidas:");
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 4; j++) {
                System.out.print("Artículo " + (i + 1) +
                                 ", Sucursal " + (j + 1) + ": ");
                cantidades[i][j] = teclado.nextInt();
            }
        }

        
        
        System.out.println("\nCantidad total vendida de cada artículo:");
        for (int i = 0; i < 5; i++) {
            int totalArticulo = 0;

            for (int j = 0; j < 4; j++) {
                totalArticulo += cantidades[i][j];
            }

            System.out.println("Artículo " + (i + 1) + ": " + totalArticulo);
        }

        
        int totalSucursal2 = 0;
        for (int i = 0; i < 5; i++) {
            totalSucursal2 += cantidades[i][1];
        }

        System.out.println("\nCantidad total de artículos en la sucursal 2: "
                           + totalSucursal2);

        
        System.out.println("Cantidad del artículo 3 en la sucursal 1: "
                           + cantidades[2][0]);

       
        double[] recaudacionSucursal = new double[4];

        for (int j = 0; j < 4; j++) {
            for (int i = 0; i < 5; i++) {
                recaudacionSucursal[j] += cantidades[i][j] * precios[i];
            }
        }

        System.out.println("\nRecaudación por sucursal:");
        for (int j = 0; j < 4; j++) {
            System.out.println("Sucursal " + (j + 1) + ": $"
                               + recaudacionSucursal[j]);
        }

        double totalEmpresa = 0;

        for (int j = 0; j < 4; j++) {
            totalEmpresa += recaudacionSucursal[j];
        }

        System.out.println("\nRecaudación total de la empresa: $"
                           + totalEmpresa);

       
        int sucursalMayor = 0;

        for (int j = 1; j < 4; j++) {
            if (recaudacionSucursal[j] > recaudacionSucursal[sucursalMayor]) {
                sucursalMayor = j;
            }
        }

        System.out.println("Sucursal con mayor recaudación: Sucursal "
                           + (sucursalMayor + 1)
                           + " ($" + recaudacionSucursal[sucursalMayor] + ")");

        teclado.close();
    }
}
