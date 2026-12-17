package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * 3.06 · Copia independiente de una pila
 * StackEjercicio5
 */
public class StackEjercicio6 {

     static Deque<Integer> copy(Deque<Integer> original) {
        if (original == null) {
            throw new IllegalArgumentException("La pila no puede ser nula");
        }

        Deque<Integer> auxiliar = new ArrayDeque<>();
        while (!original.isEmpty()) {
            auxiliar.push(original.pop());
        }

        Deque<Integer> copia = new ArrayDeque<>();
        while (!auxiliar.isEmpty()) {
            int valor = auxiliar.pop();
            original.push(valor);
            copia.push(valor);
        }
        return copia;
    }

    private static String formatear(Deque<Integer> pila) {
        return "[" + contenido(pila) + "]";
    }

    private static String contenido(Deque<Integer> pila) {
        if (pila.isEmpty()) {
            return "";
        }
        int tope = pila.pop();
        String resto = contenido(pila);
        pila.push(tope);
        return resto.isEmpty() ? String.valueOf(tope) : resto + ", " + tope;
    }

    private static void probar(String etiqueta, int... valores) {
        Deque<Integer> original = new ArrayDeque<>();
        for (int v : valores) {
            original.push(v);
        }
        Deque<Integer> copia = copy(original);
        System.out.println(etiqueta + " -> original " + formatear(original) + ", copia " + formatear(copia));
    }

    public void run() {
        probar("[1, 2, 3]", 1, 2, 3);
        probar("[]       ", new int[0]);
        probar("[5, 5]   ", 5, 5);

        Deque<Integer> original = new ArrayDeque<>();
        original.push(1);
        original.push(2);
        Deque<Integer> copia = copy(original);
        copia.push(99);
        System.out.println("push 99 en la copia -> original " + formatear(original) + ", copia " + formatear(copia));
    }
}
