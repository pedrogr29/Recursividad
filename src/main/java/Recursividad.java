public class Recursividad {

    // Método Fibonacci recursivo
    public static long fibonacci(int n) {
        if (n <= 1)
            return n;
        else
            return fibonacci(n - 1) + fibonacci(n - 2);
    }

    // Método MCD recursivo (algoritmo de Euclides)
    public static int mcd(int a, int b) {
        if (b == 0)
            return a;
        else
            return mcd(b, a % b);
    }

    // Método para contar ocurrencias de un elemento
    public static int count(Object datos[], int n, Object o) {
        if (n == 0)
            return 0;
        int count = datos[n - 1].equals(o) ? 1 : 0;
        return count + Recursividad.count(datos, n - 1, o);
    }

    // Método para invertir un arreglo recursivamente
    public static void reverse(Object datos[], int inicio, int fin) {
        if (inicio >= fin)
            return;
        Object temp = datos[inicio];
        datos[inicio] = datos[fin];
        datos[fin] = temp;
        reverse(datos, inicio + 1, fin - 1);
    }
}