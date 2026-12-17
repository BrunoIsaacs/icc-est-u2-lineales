package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * 3.09 · Pila con consulta del mínimo
 * StackEjercicio7
 */
public class StackEjercicio9 {

      static class MinStack {
        private final Deque<Integer> datos = new ArrayDeque<>();
        private final Deque<Integer> minimos = new ArrayDeque<>();

        void push(int value) {
            datos.push(value);
            if (minimos.isEmpty() || value <= minimos.peek()) {
                minimos.push(value);
            }
        }

        int pop() {
            validarNoVacia();
            int value = datos.pop();
            if (value == minimos.peek()) {
                minimos.pop();
            }
            return value;
        }

        int peek() {
            validarNoVacia();
            return datos.peek();
        }

        int min() {
            validarNoVacia();
            return minimos.peek();
        }

        private void validarNoVacia() {
            if (datos.isEmpty()) {
                throw new IllegalStateException("Pila vacía");
            }
        }
    }

    private static String escenarioRepetidos() {
        MinStack pila = new MinStack();
        pila.push(5);
        pila.push(2);
        pila.push(2);
        int retirado = pila.pop();
        return "pop = " + retirado + "; min = " + pila.min();
    }

    private static String escenarioSimple() {
        MinStack pila = new MinStack();
        pila.push(4);
        pila.push(1);
        int retirado = pila.pop();
        return "pop = " + retirado + "; min = " + pila.min();
    }

    private static String escenarioVacia() {
        MinStack pila = new MinStack();
        pila.push(7);
        pila.pop();
        try {
            return "min = " + pila.min();
        } catch (IllegalStateException e) {
            return "Error: " + e.getMessage();
        }
    }

    public void run() {
        System.out.println("push 5, 2, 2, pop, min -> " + escenarioRepetidos());
        System.out.println("push 4, 1, pop, min    -> " + escenarioSimple());
        System.out.println("push 7, pop, min       -> " + escenarioVacia());
    }

}
