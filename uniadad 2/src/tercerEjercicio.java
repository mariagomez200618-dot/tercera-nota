public class tercerEjercicio {

    // Método que modifica el array
    public static void modificarArray(int[] arr) {

        for (int i = 0; i < arr.length; i++) {
            arr[i] *= 2;
        }

        System.out.println("Dentro del método: "
                + java.util.Arrays.toString(arr));
    }

    public static void main(String[] args) {

        // Crear array
        int[] numeros = {1, 2, 3, 4, 5};

        // Mostrar antes de modificar
        System.out.println("Antes de modificar: "
                + java.util.Arrays.toString(numeros));

        // Llamar al método
        modificarArray(numeros);

        // Mostrar después de modificar
        System.out.println("Después de modificar: "
                + java.util.Arrays.toString(numeros));
    }
}