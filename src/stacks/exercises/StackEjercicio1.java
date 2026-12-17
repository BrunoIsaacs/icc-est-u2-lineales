package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Optional;
/*
 * 3.01 · Registro de números
 * StackEjercicio1
*/

public class StackEjercicio1 {

    private static final String VACIA = "Pila vacía";

    
    static Optional<Integer> peekTop(Deque<Integer> stack) {
        return Optional.ofNullable(stack.peek());   
    }

    static Optional<Integer> popTop(Deque<Integer> stack) {
        return Optional.ofNullable(stack.poll());   
    }

    
    private static String mostrar(Optional<Integer> valor) {
        return valor.map(String::valueOf).orElse(VACIA);
    }

    public void run() {
        Deque<Integer> pila1 = new ArrayDeque<>();
        pila1.push(4);
        pila1.push(7);
        System.out.println("Caso 1: " + mostrar(peekTop(pila1)) + ", "
                + mostrar(popTop(pila1)) + ", " + pila1.size());

        Deque<Integer> pila2 = new ArrayDeque<>();
        System.out.println("Caso 2: " + mostrar(popTop(pila2)) + ", "
                + mostrar(peekTop(pila2)));

        Deque<Integer> pila3 = new ArrayDeque<>();
        pila3.push(10);
        pila3.push(10);
        pila3.push(25);
        System.out.println("Caso extra: pop=" + mostrar(popTop(pila3))
                + ", peek=" + mostrar(peekTop(pila3)) + ", size=" + pila3.size());
    }
    
}
