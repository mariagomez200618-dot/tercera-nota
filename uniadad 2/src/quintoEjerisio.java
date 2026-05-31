public class quintoEjerisio {
 public static void modificarCadena(String texto) {

        texto = texto + " modificado";

        System.out.println("Dentro del método: " + texto);
    }

    public static void main(String[] args) {

        String textoOriginal = "Hola";

        // Mostrar antes de modificar
        System.out.println("Antes de modificar: " + textoOriginal);

        // Llamar al método
        modificarCadena(textoOriginal);

        // Mostrar después de modificar
        System.out.println("Después de modificar: " + textoOriginal);
    }
    
}
