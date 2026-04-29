package ListaJava;
public class Q15 {
    public static void main(String[] args) {

        int[] fila = {10, 20, 30, 40, 50};
        int valor = 30;
        boolean achou = false;

        for (int i = 0; i < fila.length; i++) {
            if (fila[i] == valor) {
                achou = true;
            }
        }

        if (achou)
            System.out.println("Elemento encontrado.");
        else
            System.out.println("Elemento nao encontrado.");
    }
}