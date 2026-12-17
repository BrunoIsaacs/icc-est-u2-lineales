package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * 3.05 · Conversión decimal a binario
 * StackEjercicio4
 */
public class StackEjercicio5 {

      static String toBinary(int number) {
        if (number < 0) {
            throw new IllegalArgumentException("El número no puede ser negativo");
        }
        if (number == 0) {
            return "0";
        }

        Deque<Integer> pila = new ArrayDeque<>();
        while (number > 0) {
            pila.push(number % 2);
            number /= 2;
        }

        StringBuilder resultado = new StringBuilder();
        while (!pila.isEmpty()) {
            resultado.append(pila.pop());
        }
        return resultado.toString();
    }

    private static String probar(int entrada) {
        try {
            return toBinary(entrada);
        } catch (IllegalArgumentException e) {
            return "Error: " + e.getMessage();
        }
    }

    public void run() {
        System.out.println("13  -> " + probar(13));
        System.out.println("8   -> " + probar(8));
        System.out.println("0   -> " + probar(0));
        System.out.println("255 -> " + probar(255));
        System.out.println("-1  -> " + probar(-1));
    }
}
