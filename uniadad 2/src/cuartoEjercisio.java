public class cuartoEjercisio {
    public static int incrementar(int x) {

        x += 1;

        System.out.println("Dentro del método: x = " + x);

        return x;
    }

    public static void main(String[] args) {

        int x = 5;

        // Mostrar valor antes
        System.out.println("Antes de llamar al método: x = " + x);

        // Llamar al método y guardar el valor retornado
        x = incrementar(x);

        // Mostrar valor después
        System.out.println("Después de llamar al método: x = " + x);
    }
}
