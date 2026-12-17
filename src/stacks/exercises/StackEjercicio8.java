package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * 3.08 · Diagnóstico de delimitadores
 * StackEjercicio6
 */
public class StackEjercicio8 {

    static int diagnose(String text) {
        if (text == null) {
            throw new IllegalArgumentException("El texto no puede ser nulo");
        }

        Deque<Character> pila = new ArrayDeque<>();
        String apertura = "([{";
        String cierre = ")]}";

        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (apertura.indexOf(c) >= 0) {
                pila.push(c);
            } else if (cierre.indexOf(c) >= 0) {
                if (pila.isEmpty() || pila.pop() != apertura.charAt(cierre.indexOf(c))) {
                    return i;
                }
            }
        }

        return pila.isEmpty() ? -1 : text.length();
    }

    private static String probar(String entrada) {
        try {
            return String.valueOf(diagnose(entrada));
        } catch (IllegalArgumentException e) {
            return "Error: " + e.getMessage();
        }
    }

    public void run() {
        System.out.println("([)]   -> " + probar("([)]"));
        System.out.println("a)     -> " + probar("a)"));
        System.out.println("a(     -> " + probar("a("));
        System.out.println("{[]}   -> " + probar("{[]}"));
    }

}
