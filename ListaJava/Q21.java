package ListaJava;

import java.util.Stack;

public class Q21 {
    public static void main(String[] args) {

        Stack<Integer> pilha = new Stack<>();

        pilha.push(10);
        pilha.push(20);
        pilha.push(30);

        System.out.println("Topo da pilha: " + pilha.peek());
    }
}
