package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * 3.02 · Inversión de caracteres
 * StackEjercicio2
 */
public class StackEjercicio2 {

    static String reverse(String text) {
        if (text == null) {
            throw new IllegalArgumentException("El texto no puede ser nulo");
        }

        Deque<Character> pila = new ArrayDeque<>();
        for (char c : text.toCharArray()) {
            if (c > 127) {
                throw new IllegalArgumentException("Solo se admite ASCII, carácter inválido: '" + c + "'");
            }
            pila.push(c);
        }

        StringBuilder resultado = new StringBuilder(text.length());
        while (!pila.isEmpty()) {
            resultado.append(pila.pop());
        }
        return resultado.toString();
    }

    
    private static String probar(String entrada) {
        try {
            return "\"" + reverse(entrada) + "\"";
        } catch (IllegalArgumentException e) {
            return "Error: " + e.getMessage();
        }
    }

    public void run() {
        System.out.println("Java-> " + probar("Java"));
        System.out.println("a b -> " + probar("a b"));
        System.out.println("(vacía)     -> " + probar(""));
    }

}
