public class FibonacciRecursivo {

   
    public static int fibonacci(int n) {
        if (n == 0) {           // Caso base 1
            return 0;
        } else if (n == 1) {    // Caso base 2
            return 1;
        } else {                // Chamada recursiva
            return fibonacci(n - 1) + fibonacci(n - 2);
        }
    }

    public static void main(String[] args) {
        // Exemplo: imprimir os 10 primeiros termos
        for (int i = 0; i < 10; i++) {
            System.out.println("F(" + i + ") = " + fibonacci(i));
        }
    }
}
