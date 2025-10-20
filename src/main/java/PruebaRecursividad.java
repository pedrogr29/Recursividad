import java.util.Arrays;

public class PruebaRecursividad {

    public static void main(String[] args) {

        // Fibonacci
        System.out.println("Fibonacci de 5: " + Recursividad.fibonacci(5));
        System.out.println("Fibonacci de 40: " + Recursividad.fibonacci(40));

        // Máximo Común Divisor
        System.out.println("MCD de 45 y 75: " + Recursividad.mcd(45, 75));
        System.out.println("MCD de 47 y 91: " + Recursividad.mcd(47, 91));

        // Conteo de ocurrencias
        Integer[] arreglo1 = {1, 2, 3, 3, 2, 3, 1};
        System.out.println("Ocurrencias de 3: " + Recursividad.count(arreglo1, arreglo1.length, 3));
        System.out.println("Ocurrencias de 1: " + Recursividad.count(arreglo1, arreglo1.length, 1));

        Character[] arreglo2 = {'A', 'B', 'C', 'B', 'A', 'B', 'D'};
        System.out.println("Ocurrencias de 'C': " + Recursividad.count(arreglo2, arreglo2.length, 'C'));
        System.out.println("Ocurrencias de 'E': " + Recursividad.count(arreglo2, arreglo2.length, 'E'));

        // Invertir arreglos
        Integer[] numeros = {1, 2, 3, 4, 5};
        Recursividad.reverse(numeros, 0, numeros.length - 1);
        System.out.println("Arreglo invertido (números): " + Arrays.toString(numeros));

        Character[] letras = {'A', 'B', 'C', 'D'};
        Recursividad.reverse(letras, 0, letras.length - 1);
        System.out.println("Arreglo invertido (letras): " + Arrays.toString(letras));
    }
}
