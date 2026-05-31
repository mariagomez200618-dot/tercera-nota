public class primerEjercisio {

    // Método que intenta intercambiar los valores
    public static void intercambiar(int a, int b) {

        int tempA = a;
        a = b;
        b = tempA;

        System.out.println("Dentro del método: a = " + a + ", b = " + b);
    }

    public static void main(String[] args) {

        // Variables originales
        int a = 5;
        int b = 10;

        // Antes de llamar al método
        System.out.println("Antes de llamar al método: a = " + a + ", b = " + b);

        // Llamada al método
        intercambiar(a, b);

        // Después de llamar al método
        System.out.println("Después de llamar al método: a = " + a + ", b = " + b);
    }
}
    
