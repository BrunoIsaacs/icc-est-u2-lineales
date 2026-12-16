package stacks.demos;

import java.util.*;

/**profesor aqui tengo una, yo lo tengo importado como "import java.util.*;" 
 * por que así está en el Archivo fuente: Demo.java pero no entiendo por que
 *  vsco me importaba automaticamente "import java.util.Deque;" y "import java.util.ArrayDeque;" 
 * creo que funciona igual, pregunte a la ia pero no me dio una respuesta clara, solo dijo que 
 * funciba igual 
 */


/**
 * StackDemo1
 */
public class StackDemo1 {

    static void check(boolean ok) {
        if (!ok) throw new AssertionError("Verificación fallida");
    }

    static boolean balanced(String text) {
        Deque<Character> stack = new ArrayDeque<>();
        String open = "([{", close = ")]}";
        for (char c : text.toCharArray()) {
            if (open.indexOf(c) >= 0) stack.push(c);
            else if (close.indexOf(c) >= 0) {
                int kind = close.indexOf(c);
                if (stack.isEmpty() || stack.pop() != open.charAt(kind)) return false;
            }
        }
        return stack.isEmpty();
    }

    public void run() {
        String[] inputs = {"([])", "([)]", "", "("};
        boolean[] expected = {true, false, true, false};
        for (int i = 0; i < inputs.length; i++) {
            check(balanced(inputs[i]) == expected[i]);
            System.out.println(balanced(inputs[i]) ? "valido" : "invalido");
        }
    }

}
