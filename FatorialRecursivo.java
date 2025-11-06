public class FatorialRecursivo {

    /**
     * Calcula o fatorial de um número inteiro não negativo 'n' de forma recursiva.
     * * Nota: Para números maiores que 12, 'int' pode causar overflow.
     * Para fatoriais maiores, o tipo 'long' ou 'BigInteger' seria mais apropriado.
     * * @param n Um número inteiro não negativo.
     * @return O valor do fatorial de n (n!).
     */
    public static int calcularFatorial(int n) {
        
        // Validação básica para evitar números negativos
        if (n < 0) {
            throw new IllegalArgumentException("O fatorial é definido apenas para números inteiros não negativos.");
        }

        // 1. Caso Base: O fatorial de 0 é 1. (Condição de Parada)
        if (n == 0) {
            return 1;
        }

        // 2. Passo Recursivo: n! = n * (n-1)!
        else {
            // A função se chama com um argumento menor (n - 1)
            return n * calcularFatorial(n - 1);
        }
    }

    public static void main(String[] args) {
        int numero1 = 5;
        int resultado1 = calcularFatorial(numero1);
        System.out.println("O fatorial de " + numero1 + "! é: " + resultado1 + " (5 * 4 * 3 * 2 * 1 = 120)");

        int numero2 = 7;
        int resultado2 = calcularFatorial(numero2);
        System.out.println("O fatorial de " + numero2 + "! é: " + resultado2 + " (7! = 5040)");

        int numero3 = 0;
        int resultado3 = calcularFatorial(numero3);
        System.out.println("O fatorial de " + numero3 + "! (Caso Base) é: " + resultado3);
    }
}