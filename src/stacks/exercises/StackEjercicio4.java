package stacks.exercises;

/**3.04 · Pila de capacidad fija
 * StackEjercicio3
 */
public class StackEjercicio4 {

     static class IntStack {
        private final int[] data;
        private int size;

        IntStack(int capacity) {
            if (capacity <= 0) {
                throw new IllegalArgumentException("Capacidad inválida");
            }
            data = new int[capacity];
        }

        void push(int value) {
            if (size == data.length) {
                throw new IllegalStateException("Pila llena");
            }
            data[size] = value;
            size++;
        }

        int pop() {
            int value = peek();
            size--;
            return value;
        }

        int peek() {
            if (isEmpty()) {
                throw new IllegalStateException("Pila vacía");
            }
            return data[size - 1];
        }

        int size() {
            return size;
        }

        boolean isEmpty() {
            return size == 0;
        }
    }

    private static String escenarioLlena() {
        IntStack pila = new IntStack(2);
        pila.push(4);
        pila.push(5);
        String resultado;
        try {
            pila.push(6);
            resultado = "Aceptó 6";
        } catch (IllegalStateException e) {
            resultado = "Rechazado 6 (" + e.getMessage() + ")";
        }
        return resultado + "; tamaño = " + pila.size() + ", tope = " + pila.peek();
    }

    private static String escenarioReutilizacion() {
        IntStack pila = new IntStack(1);
        pila.push(8);
        int retirado = pila.pop();
        pila.push(9);
        return "Retorno " + retirado + "; tamaño = " + pila.size() + ", tope = " + pila.peek();
    }

    private static String escenarioVacia() {
        IntStack pila = new IntStack(2);
        String resultado;
        try {
            pila.pop();
            resultado = "Extrajo un valor";
        } catch (IllegalStateException e) {
            resultado = "Rechazado pop (" + e.getMessage() + ")";
        }
        return resultado + "; tamaño = " + pila.size() + ", vacía = " + pila.isEmpty();
    }

    public void run() {
        System.out.println("Capacidad 2; push 4, 5, 6 -> " + escenarioLlena());
        System.out.println("Capacidad 1; push 8, pop, push 9 -> " + escenarioReutilizacion());
        System.out.println("Capacidad 2; pop sobre vacía -> " + escenarioVacia());
    }
}
