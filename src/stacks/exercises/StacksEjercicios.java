package stacks.exercises;

public class StacksEjercicios {
    
    public StacksEjercicios() {
        System.out.println("\n---EJERCICIOS PRÁCTICOS ---");
        System.out.println("\n---EJERCICIO 3.01--- \n---Registro de números ---");
        new StackEjercicio1().run();
        System.out.println("\n---EJERCICIO 3.02---  \n---Inversión de caracteres---");
        new StackEjercicio2().run();
        System.out.println("\n---EJERCICIO 3.04--- \n---Pila de capacidad fija---");
        new StackEjercicio4().run();
        System.out.println("\n---EJERCICIO 3.05--- \n---Conversión decimal a binario---");
        new StackEjercicio5().run();
        System.out.println("\n---EJERCICIO 3.06--- \n---Copia independiente de una pila---");
        new StackEjercicio6().run();
        System.out.println("\n---EJERCICIO 3.08--- \n---Diagnóstico de delimitadores---");
        new StackEjercicio8().run();
        System.out.println("\n---EJERCICIO 3.09--- \n---Pila con consulta del mínimo---");
        new StackEjercicio9().run();
    }
}