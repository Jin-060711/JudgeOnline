import java.util.Arrays;

public class InvertirSinDestruir {
    public static void main(String[] args) {
        int[] datos = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        System.out.println("Original: " + Arrays.toString(datos));

        int[] resultado1 = invertir(datos);
        System.out.println("Nuevo array: " + Arrays.toString(resultado1));
        System.out.println("Original tras copiar: " + Arrays.toString(datos));

        invertirEnSitio(datos);
        System.out.println("Invertido en el sitio: " + Arrays.toString(datos));
    }

    static int[] invertir(int[] original) {
        int[] invertido = new int[original.length];
        int index = 0;
        for (int i = original.length - 1; i >= 0; i--) {
            invertido[index++] = original[i];
        }
        return invertido;
    }

    static void invertirEnSitio(int[] datos) {
        for (int i = 0; i < datos.length / 2; i++) {
            int temp = datos[i];
            int indiceOpuesto = datos.length - 1 - i;
            
            datos[i] = datos[indiceOpuesto];
            datos[indiceOpuesto] = temp;
        }
    }
}
