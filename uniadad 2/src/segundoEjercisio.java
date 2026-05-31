public class segundoEjercisio {
    public static void modificarRectangulo(Rectangulo r) {
        r.ancho = 50;
        r.alto = 30;

        System.out.println("Dentro del método:");
        System.out.println("Ancho = " + r.ancho);
        System.out.println("Alto = " + r.alto);
    }

    public static void main(String[] args) {

        // Crear objeto Rectangulo
        Rectangulo miRectangulo = new Rectangulo(10, 20);

        // Mostrar valores antes
        System.out.println("Antes de modificar:");
        System.out.println("Ancho = " + miRectangulo.ancho);
        System.out.println("Alto = " + miRectangulo.alto);

        // Llamar al método
        modificarRectangulo(miRectangulo);

        // Mostrar valores después
        System.out.println("Después de modificar:");
        System.out.println("Ancho = " + miRectangulo.ancho);
        System.out.println("Alto = " + miRectangulo.alto);
    }
}

