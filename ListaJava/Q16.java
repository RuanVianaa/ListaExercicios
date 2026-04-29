package ListaJava;
public class Q16 {
    public static void main(String[] args) {

        int[] fila = {5, 8, 12, 20, 30};
        int valor = 20;
        int pos = -1;

        for (int i = 0; i < fila.length; i++) {
            if (fila[i] == valor) {
                pos = i;
            }
        }

        System.out.println("Posicao: " + pos);
    }
}
