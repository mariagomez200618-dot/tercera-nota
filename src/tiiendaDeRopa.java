import java.util.*;

public class tiiendaDeRopa {
    public static void main(String[] args) {

        Scanner sc = new Scanner ( System.in );
        System.out.println ("ingrese el precio de la camisa");
        double precioCamisa = sc.nextDouble ();
        System.out.println ("ingrese el precio del pantalon ");
        double precioPantalon = sc.nextDouble ();

        double descuento1 = 0.15;
        double descuento2 = 0.05;

        double camisetaConDescuento = precioCamisa - (precioCamisa * descuento1);
        double pantalonConDescuento = precioPantalon - (precioPantalon * descuento1);

        double segundaCamiseta = camisetaConDescuento - (camisetaConDescuento * descuento2);

        double totalSinSegundaCamiseta = camisetaConDescuento + pantalonConDescuento;
        double totalConSegundaCamiseta = segundaCamiseta + pantalonConDescuento;

        System.out.println("Camiseta con 15% descuento: $" + camisetaConDescuento);
        System.out.println("Pantalón con 15% descuento: $" + pantalonConDescuento);
        System.out.println("Total (camiseta + pantalón): $" + totalSinSegundaCamiseta);
        System.out.println("Segunda camiseta con 5% adicional: $" + segundaCamiseta);
        System.out.println("Total comprando segunda camiseta + pantalón: $" + totalConSegundaCamiseta);
    }

}

/*Una tienda de ropa está ofreciendo una promoción en la que se aplica un descuento del 15%
sobre el precio original de cada prenda. Si una camiseta cuesta $25 y un pantalón cuesta $30,
 ¿Cuál será el precio total de ambas prendas después de aplicar el descuento? Además, si se compra
 una segunda camiseta, se
 aplica un descuento adicional del 5% sobre el precio ya descuento de la primera camiseta.*/