package ListaJava;

import java.util.Stack;

public class Q19 {
    public static void main(String[] args) {

        int numero = 25;
        int base = 2;

        Stack<Integer> pilha = new Stack<>();

        while (numero > 0) {
            pilha.push(numero % base);
            numero = numero / base;
        }

        System.out.print("Resultado: ");

        while (!pilha.isEmpty()) {
            System.out.print(pilha.pop());
        }
    }
}
