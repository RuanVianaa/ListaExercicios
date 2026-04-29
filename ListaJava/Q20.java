package ListaJava;

public class Q20 {
    public static void main(String[] args) {

        int[] fila = {2, 4, 6, 8, 10};
        boolean crescente = true;

        for (int i = 0; i < fila.length - 1; i++) {
            if (fila[i] > fila[i + 1]) {
                crescente = false;
            }
        }

        if (crescente)
            System.out.println("Fila em ordem crescente.");
        else
            System.out.println("Fila nao esta crescente.");
    }
}
